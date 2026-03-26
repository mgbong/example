package shop;

import customer.orderForm;
import java.awt.*;
import java.io.File;
import javax.swing.*;

/**
 * Reusable product card component.
 * Used in shop.java and all category JFrames.
 * Design is consistent across all pages.
 */
public class productCard extends JPanel {

    private String productName;
    private double productPrice;

    public productCard(String name, double price, String imagePath, int stock) {

        this.productName = name;
        this.productPrice = price;

        // Card background and fixed size
        setBackground(new Color(128, 70, 134));
        setPreferredSize(new Dimension(260, 370));
        setMinimumSize(new Dimension(260, 370));
        setMaximumSize(new Dimension(260, 370)); // prevents stretching in GridLayout
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        // ── IMAGE ──────────────────────────────────────────────────────────
        JLabel img = new JLabel();
        ImageIcon icon;
        try {
            File imgFile = new File(imagePath);
            if (imgFile.exists()) {
                icon = new ImageIcon(imgFile.getAbsolutePath());
            } else {
                icon = new ImageIcon(getClass().getResource("/img/preview.png"));
            }
        } catch (Exception e) {
            icon = new ImageIcon(getClass().getResource("/img/preview.png"));
        }
        Image scaled = icon.getImage().getScaledInstance(220, 180, Image.SCALE_SMOOTH);
        img.setIcon(new ImageIcon(scaled));
        add(img, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 15, 220, 180));

        // ── NAME ───────────────────────────────────────────────────────────
        JLabel lblName = new JLabel("Name: " + name);
        lblName.setForeground(Color.WHITE);
        add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 205, 220, -1));

        // ── PRICE ──────────────────────────────────────────────────────────
        JLabel lblPrice = new JLabel("Price: " + price);
        lblPrice.setForeground(Color.WHITE);
        add(lblPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 220, -1));

        // ── QUANTITY ───────────────────────────────────────────────────────
        JLabel qtyLbl = new JLabel("Quantity:");
        qtyLbl.setForeground(Color.WHITE);
        add(qtyLbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 255, -1, -1));

        JSpinner qty = new JSpinner(new SpinnerNumberModel(0, 0, stock, 1));
        add(qty, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 252, 80, 28));

        // ── CART BUTTON ────────────────────────────────────────────────────
        JButton cart = new JButton("CART");
        cart.setForeground(Color.WHITE);
        cart.setBackground(new Color(128, 70, 134));
        cart.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        cart.setFocusPainted(false);
        cart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(cart, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 295, 100, 40));

        // ── BUY NOW BUTTON ─────────────────────────────────────────────────
        JButton buy = new JButton("BUY NOW");
        buy.setForeground(Color.WHITE);
        buy.setBackground(new Color(128, 70, 134));
        buy.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        buy.setFocusPainted(false);
        buy.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(buy, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 295, 100, 40));

        // BUY NOW action
        buy.addActionListener(e -> {
            try {
                qty.commitEdit();
            } catch (java.text.ParseException ex) {
                qty.setValue(0);
            }
            int q = (Integer) qty.getValue();
            if (q <= 0) {
                JOptionPane.showMessageDialog(null, "Please select a quantity greater than 0.");
                return;
            }
            orderForm order = new orderForm(productName, productPrice, q);
            order.setVisible(true);
        });

        // CART action — add to cart logic (extend as needed)
        cart.addActionListener(e -> {
            try {
                qty.commitEdit();
            } catch (java.text.ParseException ex) {
                qty.setValue(0);
            }
            int q = (Integer) qty.getValue();
            if (q <= 0) {
                JOptionPane.showMessageDialog(null, "Please select a quantity greater than 0.");
                return;
            }
            JOptionPane.showMessageDialog(null,
                q + " x " + productName + " added to cart!");
        });
    }
}