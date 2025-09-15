package farmersystem.ui;

import farmersystem.model.Farmer;
import farmersystem.service.FarmerService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Modal dialog for adding/editing a Farmer.
 */
public class FarmerFormDialog extends JDialog {
    private JTextField txtName, txtNationalId, txtPhone, txtAcreage, txtValueChain, txtEducation, txtHousehold, txtExperience, txtDob, txtPhoto;
    private JCheckBox cbCrops, cbLivestock, cbAquaculture, cbHorticulture, cbMixed;
    private JComboBox<String> genderBox;
    private FarmerService farmerService = new FarmerService();
    private boolean saved = false;
    private Farmer editing;
    private String registeredBy;

    public FarmerFormDialog(Frame owner, Farmer editing, String registeredBy) {
        super(owner, true);
        this.editing = editing;
        this.registeredBy = registeredBy;
        setTitle(editing == null ? "Add Farmer" : "Edit Farmer");
        setSize(520, 520);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(8,8));

        JPanel form = new JPanel(new GridLayout(12,2,6,6));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        form.add(new JLabel("Full Name:")); txtName = new JTextField(); form.add(txtName);
        form.add(new JLabel("National ID:")); txtNationalId = new JTextField(); form.add(txtNationalId);
        form.add(new JLabel("Phone:")); txtPhone = new JTextField(); form.add(txtPhone);

        form.add(new JLabel("Farming Types:"));
        JPanel types = new JPanel(new GridLayout(2,3));
        cbCrops = new JCheckBox("Crops"); cbLivestock = new JCheckBox("Livestock");
        cbAquaculture = new JCheckBox("Aquaculture"); cbHorticulture = new JCheckBox("Horticulture");
        cbMixed = new JCheckBox("Mixed");
        types.add(cbCrops); types.add(cbLivestock); types.add(cbAquaculture); types.add(cbHorticulture); types.add(cbMixed);
        form.add(types);

        form.add(new JLabel("Acreage:")); txtAcreage = new JTextField(); form.add(txtAcreage);
        form.add(new JLabel("Gender:")); genderBox = new JComboBox<>(new String[]{"Male","Female","Other"}); form.add(genderBox);
        form.add(new JLabel("Main Value Chain:")); txtValueChain = new JTextField(); form.add(txtValueChain);
        form.add(new JLabel("Education Level:")); txtEducation = new JTextField(); form.add(txtEducation);
        form.add(new JLabel("Household Size:")); txtHousehold = new JTextField(); form.add(txtHousehold);
        form.add(new JLabel("Years Experience:")); txtExperience = new JTextField(); form.add(txtExperience);
        form.add(new JLabel("Date of Birth (yyyy-mm-dd):")); txtDob = new JTextField(); form.add(txtDob);
        form.add(new JLabel("Photo Path (optional):")); txtPhoto = new JTextField(); form.add(txtPhoto);

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton btnSave = new JButton("Save"); JButton btnCancel = new JButton("Cancel");
        buttons.add(btnSave); buttons.add(btnCancel);
        add(buttons, BorderLayout.SOUTH);

        if (editing != null) populate(editing);

        btnSave.addActionListener(e -> doSave());
        btnCancel.addActionListener(e -> { saved = false; dispose(); });
    }

    private void populate(Farmer f) {
        txtName.setText(f.getName());
        txtNationalId.setText(f.getNationalId()); txtNationalId.setEnabled(false);
        txtPhone.setText(f.getPhone()); txtAcreage.setText(String.valueOf(f.getAcreage()));
        txtValueChain.setText(f.getValueChain()); txtEducation.setText(f.getEducation());
        txtHousehold.setText(String.valueOf(f.getHouseholdSize())); txtExperience.setText(String.valueOf(f.getExperienceYears()));
        txtDob.setText(f.getDob()); txtPhoto.setText(f.getPhotoPath());
        genderBox.setSelectedItem(f.getGender());
        String types = f.getFarmingTypes();
        if (types != null) {
            cbCrops.setSelected(types.contains("Crops"));
            cbLivestock.setSelected(types.contains("Livestock"));
            cbAquaculture.setSelected(types.contains("Aquaculture"));
            cbHorticulture.setSelected(types.contains("Horticulture"));
            cbMixed.setSelected(types.contains("Mixed"));
        }
    }

    private void doSave() {
        try {
            String name = txtName.getText().trim();
            String nid = txtNationalId.getText().trim();
            String phone = txtPhone.getText().trim();
            double acreage = Double.parseDouble(txtAcreage.getText().trim());
            String valueChain = txtValueChain.getText().trim();
            String education = txtEducation.getText().trim();
            int household = Integer.parseInt(txtHousehold.getText().trim());
            int experience = Integer.parseInt(txtExperience.getText().trim());
            String dob = txtDob.getText().trim();
            String photo = txtPhoto.getText().trim();
            String gender = (String) genderBox.getSelectedItem();

            StringBuilder sb = new StringBuilder();
            if (cbCrops.isSelected()) sb.append("Crops;");
            if (cbLivestock.isSelected()) sb.append("Livestock;");
            if (cbAquaculture.isSelected()) sb.append("Aquaculture;");
            if (cbHorticulture.isSelected()) sb.append("Horticulture;");
            if (cbMixed.isSelected()) sb.append("Mixed;");
            String farmTypes = sb.length() > 0 ? sb.substring(0, sb.length()-1) : "";

            Farmer f = new Farmer();
            f.setName(name); f.setNationalId(nid); f.setPhone(phone); f.setFarmingTypes(farmTypes);
            f.setAcreage(acreage); f.setGender(gender); f.setValueChain(valueChain); f.setEducation(education);
            f.setHouseholdSize(household); f.setExperienceYears(experience); f.setDob(dob); f.setPhotoPath(photo);
            f.setRegisteredBy(registeredBy);
            f.setDateRegistered(LocalDate.now().format(DateTimeFormatter.ISO_DATE));

            boolean ok;
            FarmerService fs = new FarmerService();
            if (editing == null) {
                ok = fs.addFarmer(f);
                if (!ok) { JOptionPane.showMessageDialog(this, "Add failed (duplicate national ID?)."); return; }
            } else {
                ok = fs.updateFarmer(f);
                if (!ok) { JOptionPane.showMessageDialog(this, "Update failed."); return; }
            }

            saved = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Numeric fields invalid.");
        }
    }

    public boolean isSaved() { return saved; }
}