/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package shop;

import config.config;
import java.awt.*;
import java.sql.*;
import javax.swing.*;


public class category {

    // Grid panel reference kept so reloadProducts() can refresh it
    private JPanel gridPanel;

    // Private constructor — use the static install() factory instead
    private category() {}

   
    public static category install(JFrame frame, JPanel jPanel1, String category) {
        category csg = new category();
        csg.buildGrid(frame, jPanel1);
        csg.loadProducts(frame, category);
        return csg;
    }

    // ── Build the scroll+grid structure ──────────────────────────────────
    private void buildGrid(JFrame frame, JPanel jPanel1) {
        gridPanel = new JPanel();
        gridPanel.setLayout(new WrapLayout(FlowLayout.LEFT, 20, 20));
        gridPanel.setBackground(new Color(208, 176, 211));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(208, 176, 211));
        wrapper.add(gridPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(wrapper);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(new Color(208, 176, 211));

        // y=190: below nav bar (110px) + category button row (80px)
        // height=700: scroll pane fills the remaining window height;
        // the vertical scrollbar handles any overflow — no cards get cut off.
        jPanel1.add(scrollPane,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 1200, 700));
    }

    // ── Load products filtered by category ───────────────────────────────
    private void loadProducts(JFrame frame, String category) {
        gridPanel.removeAll();
        try {
            Connection con = config.connectDB();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM product WHERE status = 'Available' AND category = ?");
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                String name  = rs.getString("pname");
                double price = rs.getDouble("price");
                String image = rs.getString("image");
                int stock    = rs.getInt("stock");
                if (stock <= 0) stock = 100;
                gridPanel.add(new productCard(name, price, image, stock));
            }

            if (!found) {
                JLabel empty = new JLabel("No products available in this category.");
                empty.setForeground(Color.WHITE);
                empty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
                gridPanel.add(empty);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "DB Error: " + e.getMessage());
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    // ── WrapLayout — embedded so nothing extra to import ─────────────────
    private static class WrapLayout extends FlowLayout {
        WrapLayout(int align, int hgap, int vgap) { super(align, hgap, vgap); }

        @Override public Dimension preferredLayoutSize(Container t) { return layoutSize(t, true); }
        @Override public Dimension minimumLayoutSize(Container t) {
            Dimension d = layoutSize(t, false); d.width -= (getHgap() + 1); return d;
        }
        private Dimension layoutSize(Container target, boolean preferred) {
            synchronized (target.getTreeLock()) {
                int tw = target.getWidth();
                Container c = target;
                while (c.getSize().width == 0 && c.getParent() != null) c = c.getParent();
                tw = c.getSize().width;
                if (tw == 0) tw = Integer.MAX_VALUE;
                int hgap = getHgap(), vgap = getVgap();
                Insets ins = target.getInsets();
                int maxW = tw - (ins.left + ins.right + hgap * 2);
                Dimension dim = new Dimension(0, 0);
                int rowW = 0, rowH = 0;
                for (int i = 0; i < target.getComponentCount(); i++) {
                    Component m = target.getComponent(i);
                    if (!m.isVisible()) continue;
                    Dimension d = preferred ? m.getPreferredSize() : m.getMinimumSize();
                    if (rowW + d.width > maxW) {
                        dim.width = Math.max(dim.width, rowW);
                        dim.height += rowH + vgap; rowW = 0; rowH = 0;
                    }
                    if (rowW != 0) rowW += hgap;
                    rowW += d.width; rowH = Math.max(rowH, d.height);
                }
                dim.width = Math.max(dim.width, rowW);
                dim.height += rowH + vgap;
                dim.width  += ins.left + ins.right + hgap * 2;
                dim.height += ins.top + ins.bottom + vgap * 2;
                return dim;
            }
        }
    }
}