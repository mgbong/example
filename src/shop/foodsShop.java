/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package shop;

import admin.adminDashboard;
import config.config;
import customer.customerDashboard;
import faqs.about;
import faqs.faqsDashboard;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import main.landingform;
import main.loginForm;
import session.session;

/**
 *
 * @author DEPED - CITY OF NAGA
 */
public class foodsShop extends javax.swing.JFrame {

    /**
     * Creates new form foodsShop
     */
    public foodsShop() {
        initComponents();
        initShopGrid();
        loadProductsFromDB("Foods");
    }

    Color navcolor = new Color(128, 70, 134);
    Color navcol = new Color(208, 176, 211);
    Color bodycol = new Color(255, 255, 255);
    Color panel = new Color(196, 132, 202);
    Color panel1 = new Color(123, 79, 166);
    private JPanel gridPanel;
    private JScrollPane scrollPane;

    private void initShopGrid() {
        gridPanel = new JPanel();
        // WrapLayout (embedded below) fixes cards being cut off / not wrapping
        gridPanel.setLayout(new shop.WrapLayout(FlowLayout.LEFT, 20, 20));
        gridPanel.setBackground(new Color(208, 176, 211));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(208, 176, 211));
        wrapper.add(gridPanel, BorderLayout.NORTH);

        scrollPane = new JScrollPane(wrapper);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(new Color(208, 176, 211));

        jPanel1.add(scrollPane,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 1200, 500));
    }

    private void loadProductsFromDB(String category) {
        gridPanel.removeAll();
        try {
            Connection con = config.connectDB();
            PreparedStatement ps;

            if (category == null || category.isEmpty()) {
                ps = con.prepareStatement(
                        "SELECT * FROM product WHERE status = 'Available'");
            } else {
                ps = con.prepareStatement(
                        "SELECT * FROM product WHERE status = 'Available' AND category = ?");
                ps.setString(1, category);
            }

            ResultSet rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                String name = rs.getString("pname");
                double price = rs.getDouble("price");
                String image = rs.getString("image");
                int stock = rs.getInt("stock");
                if (stock <= 0) {
                    stock = 100;
                }
                gridPanel.add(new productCard(name, price, image, stock));
            }

            if (!found) {
                JLabel empty = new JLabel("No products found.");
                empty.setForeground(Color.WHITE);
                empty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
                gridPanel.add(empty);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        toy = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        foods = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        ess = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        collar = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        clothes = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        all = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        navpanel3 = new javax.swing.JPanel();
        caption2 = new javax.swing.JLabel();
        account2 = new javax.swing.JLabel();
        homepanel2 = new javax.swing.JPanel();
        home2 = new javax.swing.JLabel();
        shoppanel2 = new javax.swing.JPanel();
        shop2 = new javax.swing.JLabel();
        faqpanel2 = new javax.swing.JPanel();
        faqs4 = new javax.swing.JLabel();
        aboutpanel2 = new javax.swing.JPanel();
        faqs5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(208, 176, 211));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        toy.setBackground(new java.awt.Color(123, 79, 166));
        toy.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                toyMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                toyMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                toyMouseExited(evt);
            }
        });
        toy.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Toys");
        toy.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 100, -1));

        jPanel1.add(toy, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 140, 100, 40));

        foods.setBackground(new java.awt.Color(123, 79, 166));
        foods.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                foodsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                foodsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                foodsMouseExited(evt);
            }
        });
        foods.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Pet Foods");
        foods.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 100, -1));

        jPanel1.add(foods, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 140, 100, 40));

        ess.setBackground(new java.awt.Color(123, 79, 166));
        ess.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                essMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                essMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                essMouseExited(evt);
            }
        });
        ess.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Essentials");
        ess.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 100, -1));

        jPanel1.add(ess, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 140, 100, 40));

        collar.setBackground(new java.awt.Color(123, 79, 166));
        collar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                collarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                collarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                collarMouseExited(evt);
            }
        });
        collar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Collars");
        collar.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 100, -1));

        jPanel1.add(collar, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, 100, 40));

        clothes.setBackground(new java.awt.Color(123, 79, 166));
        clothes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clothesMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clothesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clothesMouseExited(evt);
            }
        });
        clothes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Clothes");
        clothes.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 10, 100, -1));

        jPanel1.add(clothes, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 140, 100, 40));

        all.setBackground(new java.awt.Color(123, 79, 166));
        all.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                allMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                allMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                allMouseExited(evt);
            }
        });
        all.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Matura MT Script Capitals", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("All");
        all.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 100, -1));

        jPanel1.add(all, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, 100, 40));

        navpanel3.setBackground(new java.awt.Color(255, 255, 255));
        navpanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        caption2.setBackground(new java.awt.Color(254, 89, 0));
        caption2.setFont(new java.awt.Font("Edwardian Script ITC", 1, 48)); // NOI18N
        caption2.setForeground(new java.awt.Color(128, 70, 134));
        caption2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        caption2.setText("Pawradise");
        navpanel3.add(caption2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 1200, -1));

        account2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/acc.png"))); // NOI18N
        navpanel3.add(account2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 40, -1, -1));

        homepanel2.setBackground(new java.awt.Color(255, 255, 255));
        homepanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        home2.setBackground(new java.awt.Color(255, 255, 255));
        home2.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        home2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        home2.setText("HOME");
        homepanel2.add(home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(homepanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 60, 90, 40));

        shoppanel2.setBackground(new java.awt.Color(255, 255, 255));
        shoppanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        shop2.setBackground(new java.awt.Color(255, 255, 255));
        shop2.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        shop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        shop2.setText("SHOP");
        shoppanel2.add(shop2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(shoppanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 60, 90, 40));

        faqpanel2.setBackground(new java.awt.Color(255, 255, 255));
        faqpanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        faqs4.setBackground(new java.awt.Color(255, 255, 255));
        faqs4.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        faqs4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        faqs4.setText("FAQS");
        faqpanel2.add(faqs4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(faqpanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 60, 90, 40));

        aboutpanel2.setBackground(new java.awt.Color(255, 255, 255));
        aboutpanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                aboutpanel2MouseClicked(evt);
            }
        });
        aboutpanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        faqs5.setBackground(new java.awt.Color(255, 255, 255));
        faqs5.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        faqs5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        faqs5.setText("ABOUT");
        aboutpanel2.add(faqs5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(aboutpanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 60, -1, 40));

        jPanel1.add(navpanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1200, 110));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 735, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void toyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_toyMouseClicked
        toyShop toy = new toyShop();
        toy.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_toyMouseClicked

    private void toyMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_toyMouseEntered
        toy.setBackground(navcolor);
    }//GEN-LAST:event_toyMouseEntered

    private void toyMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_toyMouseExited
        toy.setBackground(panel1);
    }//GEN-LAST:event_toyMouseExited

    private void foodsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_foodsMouseClicked
        foodsShop fs = new foodsShop();
        fs.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_foodsMouseClicked

    private void foodsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_foodsMouseEntered
        foods.setBackground(navcolor);
    }//GEN-LAST:event_foodsMouseEntered

    private void foodsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_foodsMouseExited
        foods.setBackground(panel1);
    }//GEN-LAST:event_foodsMouseExited

    private void essMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_essMouseClicked
        essentialsShop ess = new essentialsShop();
        ess.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_essMouseClicked

    private void essMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_essMouseEntered
        ess.setBackground(navcolor);
    }//GEN-LAST:event_essMouseEntered

    private void essMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_essMouseExited
        ess.setBackground(panel1);
    }//GEN-LAST:event_essMouseExited

    private void collarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_collarMouseClicked
        collarsShop cp = new collarsShop();
        cp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_collarMouseClicked

    private void collarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_collarMouseEntered
        collar.setBackground(navcolor);
    }//GEN-LAST:event_collarMouseEntered

    private void collarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_collarMouseExited
        collar.setBackground(panel1);
    }//GEN-LAST:event_collarMouseExited

    private void clothesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clothesMouseClicked
        clothesShop cl = new clothesShop();
        cl.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clothesMouseClicked

    private void clothesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clothesMouseEntered
        clothes.setBackground(navcolor);
    }//GEN-LAST:event_clothesMouseEntered

    private void clothesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clothesMouseExited
        clothes.setBackground(panel1);
    }//GEN-LAST:event_clothesMouseExited

    private void allMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_allMouseClicked
        shop sp = new shop();
        sp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_allMouseClicked

    private void allMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_allMouseEntered
        all.setBackground(navcolor);
    }//GEN-LAST:event_allMouseEntered

    private void allMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_allMouseExited
        all.setBackground(panel1);
    }//GEN-LAST:event_allMouseExited

    private void aboutpanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aboutpanel2MouseClicked
        about abt = new about();
        abt.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_aboutpanel2MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(foodsShop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(foodsShop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(foodsShop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(foodsShop.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new foodsShop().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aboutpanel2;
    private javax.swing.JLabel account2;
    private javax.swing.JPanel all;
    private javax.swing.JLabel caption2;
    private javax.swing.JPanel clothes;
    private javax.swing.JPanel collar;
    private javax.swing.JPanel ess;
    private javax.swing.JPanel faqpanel2;
    private javax.swing.JLabel faqs4;
    private javax.swing.JLabel faqs5;
    private javax.swing.JPanel foods;
    private javax.swing.JLabel home2;
    private javax.swing.JPanel homepanel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    private javax.swing.JPanel toy;
    // End of variables declaration//GEN-END:variables
}
