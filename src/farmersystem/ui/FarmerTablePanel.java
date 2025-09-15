package farmersystem.ui;

import farmersystem.model.Farmer;
import farmersystem.service.FarmerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Table panel used by both admin (all) and user (their own) dashboards.
 */
public class FarmerTablePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private FarmerService fs = new FarmerService();
    private String filterByUser; // null => show all; else show only registered_by

    public FarmerTablePanel(String filterByUser) {
        this.filterByUser = filterByUser;
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Name","National ID","Phone","Types","Acreage","Gender","VC","RegisteredBy","Date"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        refresh();

        JPanel top = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnRefresh = new JButton("Refresh");
        top.add(btnAdd); top.add(btnEdit); top.add(btnDelete); top.add(btnRefresh);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> {
            FarmerFormDialog dlg = new FarmerFormDialog(SwingUtilities.getWindowAncestor(this) instanceof JFrame ? (JFrame)SwingUtilities.getWindowAncestor(this) : null, null, filterByUser == null ? "admin" : filterByUser);
            dlg.setVisible(true);
            if (dlg.isSaved()) refresh();
        });

        btnEdit.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this, "Select a row"); return; }
            String nid = (String) model.getValueAt(r, 1);
            Farmer f = fs.findByNationalId(nid);
            if (f == null) { JOptionPane.showMessageDialog(this, "Farmer not found"); return; }
            FarmerFormDialog dlg = new FarmerFormDialog((JFrame)SwingUtilities.getWindowAncestor(this), f, f.getRegisteredBy());
            dlg.setVisible(true);
            if (dlg.isSaved()) refresh();
        });

        btnDelete.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r == -1) { JOptionPane.showMessageDialog(this, "Select a row"); return; }
            String nid = (String) model.getValueAt(r, 1);
            int ans = JOptionPane.showConfirmDialog(this, "Delete farmer " + nid + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                boolean ok = fs.deleteFarmer(nid);
                if (ok) JOptionPane.showMessageDialog(this, "Deleted");
                else JOptionPane.showMessageDialog(this, "Delete failed");
                refresh();
            }
        });

        btnRefresh.addActionListener(e -> refresh());
    }

    public void refresh() {
        model.setRowCount(0);
        List<Farmer> list = filterByUser == null ? fs.listAll() : fs.listByUser(filterByUser);
        for (Farmer f : list) {
            model.addRow(new Object[]{
                    f.getName(), f.getNationalId(), f.getPhone(), f.getFarmingTypes(),
                    f.getAcreage(), f.getGender(), f.getValueChain(), f.getRegisteredBy(), f.getDateRegistered()
            });
        }
    }
}