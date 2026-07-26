package Ekranlar;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;

public class TasarimAraclari {

    public static void gradientArkaplanUygula(JFrame frame) {
        Container mevcutIcerik = frame.getContentPane();
        
        if (mevcutIcerik instanceof JComponent) {
            ((JComponent) mevcutIcerik).setOpaque(false);
        }
        
        // İçindeki tüm panelleri saydam yap
        saydamYap(mevcutIcerik);
        
        // Gradient çizen yeni ana panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                
                // Oyun temasına uygun koyu mor/lacivert bir gradient
                Color c1 = new Color(20, 20, 30); // Koyu gri-mavi
                Color c2 = new Color(45, 20, 60); // Koyu mor
                
                GradientPaint gp = new GradientPaint(0, 0, c1, w, h, c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        
        gradientPanel.setLayout(new java.awt.BorderLayout());
        gradientPanel.add(mevcutIcerik, java.awt.BorderLayout.CENTER);
        
        frame.setContentPane(gradientPanel);
        
        // Buton ve yazıları da modernleştir
        renkleriDuzenle(mevcutIcerik);
    }

    private static void saydamYap(Container container) {
        for (Component c : container.getComponents()) {
            if (c instanceof JPanel) {
                ((JPanel) c).setOpaque(false);
                saydamYap((Container) c);
            } else if (c instanceof JScrollPane) {
                ((JScrollPane) c).setOpaque(false);
                ((JScrollPane) c).getViewport().setOpaque(false);
                saydamYap((Container) c);
            } else if (c instanceof JTabbedPane) {
                ((JTabbedPane) c).setOpaque(false);
                saydamYap((Container) c);
            }
        }
    }

    private static void renkleriDuzenle(Container container) {
        for (Component c : container.getComponents()) {
            if (c instanceof JButton) {
                JButton btn = (JButton) c;
                btn.setBackground(new Color(108, 92, 231)); // Modern morumsu mavi
                btn.setForeground(Color.WHITE);
                btn.setFocusPainted(false);
                btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            } else if (c instanceof javax.swing.JLabel) {
                c.setForeground(new Color(236, 240, 241)); // Açık gri/beyaz
            } else if (c instanceof Container) {
                renkleriDuzenle((Container) c);
            }
        }
    }
}
