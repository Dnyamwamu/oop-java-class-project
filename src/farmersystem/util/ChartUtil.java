package farmersystem.util;

import farmersystem.model.Farmer;
import farmersystem.service.FarmerService;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Simple chart panel using Java2D to show distribution for demo (no extra libs required).
 */
public class ChartUtil {

    // Simple pie-like panel drawing categories by count
    public static JPanel createFarmingTypeDistributionPanel() {
        FarmerService fs = new FarmerService();
        List<Farmer> all = fs.listAll();
        Map<String, Integer> counts = new HashMap<>();
        for (Farmer f : all) {
            String types = f.getFarmingTypes();
            if (types == null) continue;
            for (String t : types.split(";")) {
                counts.put(t, counts.getOrDefault(t, 0) + 1);
            }
        }
        return new SimplePiePanel(counts);
    }

    // Basic bar chart for value chains
    public static JPanel createValueChainBarPanel() {
        FarmerService fs = new FarmerService();
        List<Farmer> all = fs.listAll();
        Map<String, Integer> counts = new HashMap<>();
        for (Farmer f : all) {
            String vc = f.getValueChain();
            counts.put(vc == null || vc.isEmpty() ? "Unknown" : vc, counts.getOrDefault(vc, 0) + 1);
        }
        return new SimpleBarPanel(counts);
    }

    // Inner classes implement paintComponent
    private static class SimplePiePanel extends JPanel {
        private Map<String, Integer> map;
        SimplePiePanel(Map<String,Integer> map) { this.map = map; setPreferredSize(new Dimension(400,300)); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (map.isEmpty()) {
                g.drawString("No data to show", 10, 20);
                return;
            }
            int total = map.values().stream().mapToInt(Integer::intValue).sum();
            int start = 0;
            int x = 10, y = 10, w = 260, h = 260;
            int i=0;
            Color[] palette = {Color.BLUE, Color.GREEN, Color.MAGENTA, Color.ORANGE, Color.CYAN, Color.PINK};
            for (Map.Entry<String,Integer> e : map.entrySet()) {
                int value = e.getValue();
                int angle = Math.round(value * 360f / total);
                g.setColor(palette[i % palette.length]);
                g.fillArc(x, y, w, h, start, angle);
                // legend
                g.fillRect(x + w + 20, y + i*20, 12, 12);
                g.setColor(Color.BLACK);
                g.drawString(String.format("%s (%d)", e.getKey(), value), x + w + 36, y + 12 + i*20);
                start += angle;
                i++;
            }
        }
    }

    private static class SimpleBarPanel extends JPanel {
        private Map<String,Integer> map;
        SimpleBarPanel(Map<String,Integer> map) { this.map = map; setPreferredSize(new Dimension(500,300)); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (map.isEmpty()) { g.drawString("No data", 10, 20); return; }
            int x = 20, y = 40;
            int barHeight = 20;
            int max = map.values().stream().mapToInt(Integer::intValue).max().orElse(1);
            int scale = 300 / max;
            int i=0;
            for (Map.Entry<String,Integer> e : map.entrySet()) {
                g.setColor(Color.GRAY);
                int length = e.getValue() * scale;
                g.fillRect(x, y + i*(barHeight+10), length, barHeight);
                g.setColor(Color.BLACK);
                g.drawString(e.getKey() + " ("+e.getValue()+")", x + length + 8, y + i*(barHeight+10) + 15);
                i++;
            }
        }
    }
}