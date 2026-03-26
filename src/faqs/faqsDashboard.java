/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package faqs;

import admin.adminDashboard;
import customer.customerDashboard;
import java.awt.Color;
import main.landingform;
import main.loginForm;
import session.session;
import shop.shop;

/**
 *
 * @author DEPED - CITY OF NAGA
 */
public class faqsDashboard extends javax.swing.JFrame {

    /**
     * Creates new form faqsDashboard
     */
    public faqsDashboard() {
        initComponents();
        anslabel1.setVisible(false);
        anslabel2.setVisible(false);
        anslabel3.setVisible(false);
    }
    Color navcolor = new Color(128, 70, 134);
    Color navcol = new Color(208, 176, 211);
    Color bodycol = new Color(255, 255, 255);
    Color panel = new Color(196, 132, 202);

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panel1 = new javax.swing.JPanel();
        anslabel1 = new javax.swing.JLabel();
        panel2 = new javax.swing.JPanel();
        anslabel2 = new javax.swing.JLabel();
        panel3 = new javax.swing.JPanel();
        anslabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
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
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 48)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Got a question?");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 1200, -1));

        jLabel3.setFont(new java.awt.Font("Edwardian Script ITC", 1, 48)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("We've got answers.");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 1200, 50));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Everything you need to know about shopping at Pawradise —");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 1200, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("for you and your furry family.");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 1200, 40));

        panel1.setBackground(new java.awt.Color(128, 70, 134));
        panel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        panel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        anslabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        anslabel1.setForeground(new java.awt.Color(255, 255, 255));
        anslabel1.setText("Standard delivery takes 3–5 business days within the same province. For orders outside your region, expect 5–8 business days.");
        panel1.add(anslabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1030, -1));

        jPanel1.add(panel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, 1080, 40));

        panel2.setBackground(new java.awt.Color(128, 70, 134));
        panel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        panel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        anslabel2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        anslabel2.setForeground(new java.awt.Color(255, 255, 255));
        anslabel2.setText("Yes! You can also log in to your Pawradise account and view real-time order status under \"My Orders.\"");
        panel2.add(anslabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1030, 20));

        jPanel1.add(panel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 470, 1080, 40));

        panel3.setBackground(new java.awt.Color(128, 70, 134));
        panel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        panel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        anslabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        anslabel3.setForeground(new java.awt.Color(255, 255, 255));
        anslabel3.setText("We accept Cash on Delivery (COD), GCash, Maya, bank transfer, and major credit/debit cards.");
        panel3.add(anslabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1030, -1));

        jPanel1.add(panel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 570, 1080, 40));

        jButton1.setBackground(new java.awt.Color(196, 132, 202));
        jButton1.setText("How long does my delivery takes?");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton1.setOpaque(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 330, 320, 30));

        jButton2.setBackground(new java.awt.Color(196, 132, 202));
        jButton2.setText("How long does my delivery takes?");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton2.setOpaque(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, 320, 30));

        jButton3.setBackground(new java.awt.Color(196, 132, 202));
        jButton3.setText("What payment method you you accept?");
        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton3.setOpaque(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 530, 320, 30));

        navpanel3.setBackground(new java.awt.Color(255, 255, 255));
        navpanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        caption2.setBackground(new java.awt.Color(254, 89, 0));
        caption2.setFont(new java.awt.Font("Edwardian Script ITC", 1, 48)); // NOI18N
        caption2.setForeground(new java.awt.Color(128, 70, 134));
        caption2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        caption2.setText("Pawradise");
        navpanel3.add(caption2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 1200, -1));

        account2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/acc.png"))); // NOI18N
        account2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                account2MouseClicked(evt);
            }
        });
        navpanel3.add(account2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 40, -1, -1));

        homepanel2.setBackground(new java.awt.Color(255, 255, 255));
        homepanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                homepanel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                homepanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                homepanel2MouseExited(evt);
            }
        });
        homepanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        home2.setBackground(new java.awt.Color(255, 255, 255));
        home2.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        home2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        home2.setText("HOME");
        homepanel2.add(home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(homepanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 60, 90, 40));

        shoppanel2.setBackground(new java.awt.Color(255, 255, 255));
        shoppanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                shoppanel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                shoppanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                shoppanel2MouseExited(evt);
            }
        });
        shoppanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        shop2.setBackground(new java.awt.Color(255, 255, 255));
        shop2.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        shop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        shop2.setText("SHOP");
        shoppanel2.add(shop2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, -1));

        navpanel3.add(shoppanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 60, 90, 40));

        faqpanel2.setBackground(new java.awt.Color(255, 255, 255));
        faqpanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                faqpanel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                faqpanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                faqpanel2MouseExited(evt);
            }
        });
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
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                aboutpanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                aboutpanel2MouseExited(evt);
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 730, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        anslabel3.setVisible(!anslabel3.isVisible());
        panel3.revalidate();
        panel3.repaint();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        anslabel1.setVisible(!anslabel1.isVisible());
        panel1.revalidate();
        panel1.repaint();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       anslabel2.setVisible(!anslabel2.isVisible());
        panel2.revalidate();
        panel2.repaint();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void account2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_account2MouseClicked
        session ses = session.getInstance();

        if (!ses.isLoggedIn()) {
            loginForm lf = new loginForm();
            lf.setLocationRelativeTo(null);
            lf.setVisible(true);
            this.dispose();
            return;
        }

        String type = ses.getUserType();

        if (type != null) {

            switch (type.toLowerCase()) {

                case "admin":
                adminDashboard ad = new adminDashboard();
                ad.setLocationRelativeTo(null);
                ad.setVisible(true);
                break;

                case "customer":
                customerDashboard cd = new customerDashboard();
                cd.setLocationRelativeTo(null);
                cd.setVisible(true);
                break;

                default:
                new loginForm().setVisible(true);
                break;
            }

            this.dispose();
        }
    }//GEN-LAST:event_account2MouseClicked

    private void homepanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homepanel2MouseClicked
        landingform lf = new landingform();
        lf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homepanel2MouseClicked

    private void homepanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homepanel2MouseEntered
        homepanel2.setBackground(navcol);
    }//GEN-LAST:event_homepanel2MouseEntered

    private void homepanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homepanel2MouseExited
        homepanel2.setBackground(bodycol);
    }//GEN-LAST:event_homepanel2MouseExited

    private void shoppanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_shoppanel2MouseClicked
        new shop().setVisible(false);
        this.dispose();
    }//GEN-LAST:event_shoppanel2MouseClicked

    private void shoppanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_shoppanel2MouseEntered
        shoppanel2.setBackground(navcol);
    }//GEN-LAST:event_shoppanel2MouseEntered

    private void shoppanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_shoppanel2MouseExited
        shoppanel2.setBackground(bodycol);
    }//GEN-LAST:event_shoppanel2MouseExited

    private void faqpanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_faqpanel2MouseClicked
        faqsDashboard fq =  new faqsDashboard();
        fq.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_faqpanel2MouseClicked

    private void faqpanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_faqpanel2MouseEntered
        faqpanel2.setBackground(navcol);
    }//GEN-LAST:event_faqpanel2MouseEntered

    private void faqpanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_faqpanel2MouseExited
        faqpanel2.setBackground(bodycol);
    }//GEN-LAST:event_faqpanel2MouseExited

    private void aboutpanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aboutpanel2MouseClicked
        about abt = new about();
        abt.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_aboutpanel2MouseClicked

    private void aboutpanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aboutpanel2MouseEntered
        aboutpanel2.setBackground(navcol);
    }//GEN-LAST:event_aboutpanel2MouseEntered

    private void aboutpanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aboutpanel2MouseExited
        aboutpanel2.setBackground(bodycol);
    }//GEN-LAST:event_aboutpanel2MouseExited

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
            java.util.logging.Logger.getLogger(faqsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(faqsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(faqsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(faqsDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new faqsDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aboutpanel2;
    private javax.swing.JLabel account2;
    private javax.swing.JLabel anslabel1;
    private javax.swing.JLabel anslabel2;
    private javax.swing.JLabel anslabel3;
    private javax.swing.JLabel caption2;
    private javax.swing.JPanel faqpanel2;
    private javax.swing.JLabel faqs4;
    private javax.swing.JLabel faqs5;
    private javax.swing.JLabel home2;
    private javax.swing.JPanel homepanel2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel panel3;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    // End of variables declaration//GEN-END:variables
}
