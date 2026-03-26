/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import config.config;
import customer.customerDashboard;
import faqs.about;
import faqs.faqsDashboard;
import java.awt.Color;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import main.landingform;
import main.loginForm;
import net.proteanit.sql.DbUtils;
import shop.shop;
import session.session;
import java.sql.Connection;

public class adminDashboard extends javax.swing.JFrame {

    private session userSession;
    private config con;

    private javax.swing.JLabel grossSalesValue;
    private javax.swing.JLabel transactionsValue;
    private javax.swing.JLabel netSalesValue;

    public adminDashboard() {

        initComponents();
        // salespanel2 is 250px wide — gross sales value label
        grossSalesValue = new javax.swing.JLabel();
        grossSalesValue.setFont(new java.awt.Font("Tahoma", 1, 28));
        grossSalesValue.setForeground(new java.awt.Color(255, 255, 255));
        grossSalesValue.setText("₱0.00");
        grossSalesValue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        salespanel2.add(grossSalesValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 250, 40));

        // customerpanel2 is 260px wide — transactions value label
        transactionsValue = new javax.swing.JLabel();
        transactionsValue.setFont(new java.awt.Font("Tahoma", 1, 28));
        transactionsValue.setForeground(new java.awt.Color(255, 255, 255));
        transactionsValue.setText("0");
        transactionsValue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        customerpanel2.add(transactionsValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 260, 40));

        // order panel is 260px wide — net sales value label
        netSalesValue = new javax.swing.JLabel();
        netSalesValue.setFont(new java.awt.Font("Tahoma", 1, 28));
        netSalesValue.setForeground(new java.awt.Color(255, 255, 255));
        netSalesValue.setText("₱0.00");
        netSalesValue.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        order.add(netSalesValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 260, 40));

        userSession = session.getInstance();
        con = new config();

        if (!userSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(this, "Please login first!", "Access Denied", JOptionPane.ERROR_MESSAGE);
            returnToLogin();
            return;
        }
        if (!userSession.getUserType().equalsIgnoreCase("admin")) {
            JOptionPane.showMessageDialog(this, "Admin access only!", "Unauthorized", JOptionPane.ERROR_MESSAGE);
            returnToLogin();
            return;
        }
        loadAdminData();
        loadSalesData();
    }

    private void loadAdminData() {
        usn12.setText(userSession.getUsername());
        usn13.setText(userSession.getUsername());
        System.out.println("Admin session loaded: " + userSession.toString());
        // Load tables on startup
        displayOrders("");
    }

    /**
     * Load sales data and display in cards
     */
    private void loadSalesData() {
        try {
            // Get total sales
            ResultSet totalSales = con.getData("SELECT SUM(total) as total FROM tbl_order");
            double grossSales = 0;
            if (totalSales != null && totalSales.next()) {
                grossSales = totalSales.getDouble("total");
            }

            // Get transaction count
            ResultSet transCount = con.getData("SELECT COUNT(*) as count FROM tbl_order");
            int transactions = 0;
            if (transCount != null && transCount.next()) {
                transactions = transCount.getInt("count");
            }

            // Net sales (can be adjusted as needed)
            double netSales = grossSales * 0.95; // 5% deduction for example

            // Update labels
            grossSalesValue.setText("₱" + String.format("%,.2f", grossSales));
            transactionsValue.setText(String.valueOf(transactions));
            netSalesValue.setText("₱" + String.format("%,.2f", netSales));

        } catch (SQLException ex) {
            System.err.println("Error loading sales data: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public void displayOrders(String search) {
        try {
            config conn = new config();
            ResultSet rs;
            String query;
            if (search == null || search.trim().isEmpty()) {
                query = "SELECT o_id AS 'Order ID', "
                        + "fname || ' ' || lname AS 'Customer Name', "
                        + "pname AS 'Product', "
                        + "quantity AS 'Qty', "
                        + "total AS 'Total (₱)', "
                        + "payment AS 'Payment', "
                        + "status AS 'Status' "
                        + "FROM tbl_order";
                rs = conn.getData(query);
            } else {
                String like = "%" + search.trim() + "%";
                query = "SELECT o_id AS 'Order ID', "
                        + "fname || ' ' || lname AS 'Customer Name', "
                        + "pname AS 'Product', "
                        + "quantity AS 'Qty', "
                        + "total AS 'Total (₱)', "
                        + "payment AS 'Payment', "
                        + "status AS 'Status' "
                        + "FROM tbl_order "
                        + "WHERE fname LIKE '" + like + "' "
                        + "OR lname LIKE '" + like + "' "
                        + "OR pname LIKE '" + like + "'";
                rs = conn.getData(query);
            }
            recent_order.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException ex) {
            System.out.println("Error loading orders: " + ex.getMessage());
        }
    }

        Color navcolor = new Color(128, 70, 134);
        Color navcol = new Color(208, 176, 211);
        Color bodycol = new Color(255, 255, 255);
        Color panel = new Color(123, 79, 166);
        Color cardColor = new Color(140, 90, 150);

        /**
         * This method is called from within the constructor to initialize the
         * form. WARNING: Do NOT modify this code. The content of this method is
         * always regenerated by the Form Editor.
         */
        @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        navpanel = new javax.swing.JPanel();
        userpanel = new javax.swing.JPanel();
        userlabel = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        dashpanel = new javax.swing.JPanel();
        dashlabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        salespanel = new javax.swing.JPanel();
        prodlabel = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        orderpanel = new javax.swing.JPanel();
        orderlabel = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        reportpanel = new javax.swing.JPanel();
        reportlabel = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        customerpanel = new javax.swing.JPanel();
        customerlabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        usn12 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        salespanel2 = new javax.swing.JPanel();
        sallabel = new javax.swing.JLabel();
        order = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        customerpanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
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
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        usn13 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        recent_order = new javax.swing.JTable();
        jLabel17 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(208, 176, 211));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        navpanel.setBackground(new java.awt.Color(128, 70, 134));
        navpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userpanel.setBackground(new java.awt.Color(128, 70, 134));
        userpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                userpanelMouseExited(evt);
            }
        });
        userpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userlabel.setBackground(new java.awt.Color(254, 89, 0));
        userlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        userlabel.setForeground(new java.awt.Color(255, 255, 255));
        userlabel.setText("USERS");
        userpanel.add(userlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 210, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/user.png"))); // NOI18N
        userpanel.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        navpanel.add(userpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 280, 60));

        dashpanel.setBackground(new java.awt.Color(128, 70, 134));
        dashpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dashpanelMouseExited(evt);
            }
        });
        dashpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        dashlabel.setForeground(new java.awt.Color(255, 255, 255));
        dashlabel.setText("DASHBOARD");
        dashpanel.add(dashlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 210, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/dash.png"))); // NOI18N
        dashpanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        navpanel.add(dashpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 280, 60));

        salespanel.setBackground(new java.awt.Color(128, 70, 134));
        salespanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salespanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                salespanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                salespanelMouseExited(evt);
            }
        });
        salespanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        prodlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        prodlabel.setForeground(new java.awt.Color(255, 255, 255));
        prodlabel.setText("PRODUCTS");
        salespanel.add(prodlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(72, 20, 210, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/sales.png"))); // NOI18N
        salespanel.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, 20));

        navpanel.add(salespanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 280, 60));

        orderpanel.setBackground(new java.awt.Color(128, 70, 134));
        orderpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                orderpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                orderpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                orderpanelMouseExited(evt);
            }
        });
        orderpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        orderlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        orderlabel.setForeground(new java.awt.Color(255, 255, 255));
        orderlabel.setText("ORDERS");
        orderpanel.add(orderlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 20, 210, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/order.png"))); // NOI18N
        orderpanel.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        navpanel.add(orderpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 280, 60));

        reportpanel.setBackground(new java.awt.Color(128, 70, 134));
        reportpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reportpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                reportpanelMouseExited(evt);
            }
        });
        reportpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        reportlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        reportlabel.setForeground(new java.awt.Color(255, 255, 255));
        reportlabel.setText("REPORTS");
        reportpanel.add(reportlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(69, 20, 210, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/report.png"))); // NOI18N
        reportpanel.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        navpanel.add(reportpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 280, 60));

        customerpanel.setBackground(new java.awt.Color(128, 70, 134));
        customerpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                customerpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                customerpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                customerpanelMouseExited(evt);
            }
        });
        customerpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        customerlabel.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        customerlabel.setForeground(new java.awt.Color(255, 255, 255));
        customerlabel.setText("CUSTOMER");
        customerpanel.add(customerlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 20, 210, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/customer.png"))); // NOI18N
        customerpanel.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        navpanel.add(customerpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 400, 280, 60));

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Main");
        navpanel.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        jLabel19.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Manage");
        navpanel.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, -1, -1));

        usn12.setBackground(new java.awt.Color(255, 255, 255));
        usn12.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        usn12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        navpanel.add(usn12, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, 100, 20));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icon9.png"))); // NOI18N
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        navpanel.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 280, 90));

        logout.setBackground(new java.awt.Color(51, 51, 51));
        logout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
        });
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setBackground(new java.awt.Color(255, 255, 255));
        jLabel24.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("LOGOUT");
        logout.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 30));

        navpanel.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 580, 90, 30));

        jPanel1.add(navpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 280, 620));

        salespanel2.setBackground(new java.awt.Color(123, 79, 166));
        salespanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(74, 45, 107), 3));
        salespanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                salespanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                salespanel2MouseExited(evt);
            }
        });
        salespanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sallabel.setFont(new java.awt.Font("Vivaldi", 1, 30)); // NOI18N
        sallabel.setForeground(new java.awt.Color(255, 255, 255));
        sallabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sallabel.setText("Gross Sales");
        salespanel2.add(sallabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 230, -1));

        jPanel1.add(salespanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 280, 250, 150));

        order.setBackground(new java.awt.Color(123, 79, 166));
        order.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(74, 45, 107), 3));
        order.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                orderMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                orderMouseExited(evt);
            }
        });
        order.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(254, 89, 0));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-order-96.png"))); // NOI18N
        jPanel9.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 69, -1, -1));

        jLabel26.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("ORDERS");
        jPanel9.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 16, 240, -1));

        order.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 440, 240, 190));

        jLabel15.setFont(new java.awt.Font("Vivaldi", 1, 30)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Net Sales");
        order.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, -1));

        jPanel1.add(order, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 280, 260, 150));

        customerpanel2.setBackground(new java.awt.Color(123, 79, 166));
        customerpanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(74, 45, 107), 3));
        customerpanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                customerpanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                customerpanel2MouseExited(evt);
            }
        });
        customerpanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Vivaldi", 1, 30)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Transactions");
        customerpanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, -1));

        jPanel1.add(customerpanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 280, 260, 150));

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

        jPanel2.setBackground(new java.awt.Color(123, 79, 166));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Admin Account");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 190, 50));

        usn13.setBackground(new java.awt.Color(255, 255, 255));
        usn13.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        usn13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jPanel2.add(usn13, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 130, 50));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("Welcome, ");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 100, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 150, 770, 110));

        recent_order.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        recent_order.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        recent_order.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        recent_order.setSelectionBackground(new java.awt.Color(208, 176, 211));
        jScrollPane1.setViewportView(recent_order);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 500, 850, 220));

        jLabel17.setFont(new java.awt.Font("Vivaldi", 1, 30)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Recent Orders");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, 190, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 730, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    

    

    private void returnToLogin() {
        new loginForm().setVisible(true);
        this.dispose();
    }

    private void salespanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanel2MouseEntered
        salespanel2.setBackground(navcolor);
    }//GEN-LAST:event_salespanel2MouseEntered

    private void salespanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanel2MouseExited
        salespanel2.setBackground(panel);
    }//GEN-LAST:event_salespanel2MouseExited

    private void customerpanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanel2MouseEntered
        customerpanel2.setBackground(navcolor);
    }//GEN-LAST:event_customerpanel2MouseEntered

    private void customerpanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanel2MouseExited
        customerpanel2.setBackground(panel);
    }//GEN-LAST:event_customerpanel2MouseExited

    private void userpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userpanelMouseClicked
        userTable us = new userTable();
        us.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_userpanelMouseClicked

    private void userpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userpanelMouseEntered
        userpanel.setBackground(navcol);
    }//GEN-LAST:event_userpanelMouseEntered

    private void userpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userpanelMouseExited
        userpanel.setBackground(navcolor);
    }//GEN-LAST:event_userpanelMouseExited

    private void dashpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashpanelMouseEntered
        dashpanel.setBackground(navcol);
    }//GEN-LAST:event_dashpanelMouseEntered

    private void dashpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashpanelMouseExited
        dashpanel.setBackground(navcolor);
    }//GEN-LAST:event_dashpanelMouseExited

    private void salespanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseEntered
        salespanel.setBackground(navcol);
    }//GEN-LAST:event_salespanelMouseEntered

    private void salespanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseExited
        salespanel.setBackground(navcolor);
    }//GEN-LAST:event_salespanelMouseExited

    private void orderpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseEntered
        orderpanel.setBackground(navcol);
    }//GEN-LAST:event_orderpanelMouseEntered

    private void orderpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseExited
        orderpanel.setBackground(navcolor);
    }//GEN-LAST:event_orderpanelMouseExited

    private void customerpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseEntered
        customerpanel.setBackground(navcol);
    }//GEN-LAST:event_customerpanelMouseEntered

    private void customerpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseExited
        customerpanel.setBackground(navcolor);
    }//GEN-LAST:event_customerpanelMouseExited

    private void reportpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseEntered
        reportpanel.setBackground(navcol);
    }//GEN-LAST:event_reportpanelMouseEntered

    private void reportpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseExited
        reportpanel.setBackground(navcolor);
    }//GEN-LAST:event_reportpanelMouseExited

    private void orderMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderMouseEntered
        order.setBackground(navcolor);
    }//GEN-LAST:event_orderMouseEntered

    private void orderMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderMouseExited
        order.setBackground(panel);
    }//GEN-LAST:event_orderMouseExited

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        adminAccount aa = new adminAccount();
        aa.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

    private void orderpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseClicked
        order or = new order();
        or.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_orderpanelMouseClicked

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Log Out", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            session.getInstance().logout();
            loginForm lf = new loginForm();
            lf.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_logoutMouseClicked

    private void reportpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseClicked
        reportDashboard rd = new reportDashboard();
        rd.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_reportpanelMouseClicked

    private void customerpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseClicked
        customer cus = new customer();
        cus.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_customerpanelMouseClicked

    private void salespanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseClicked
        productDash pd = new productDash();
        pd.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_salespanelMouseClicked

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
        new shop().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_shoppanel2MouseClicked

    private void shoppanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_shoppanel2MouseEntered
        shoppanel2.setBackground(navcol);
    }//GEN-LAST:event_shoppanel2MouseEntered

    private void shoppanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_shoppanel2MouseExited
        shoppanel2.setBackground(bodycol);
    }//GEN-LAST:event_shoppanel2MouseExited

    private void faqpanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_faqpanel2MouseClicked
        faqsDashboard fq = new faqsDashboard();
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
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminDashboard().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aboutpanel2;
    private javax.swing.JLabel account2;
    private javax.swing.JLabel caption2;
    private javax.swing.JLabel customerlabel;
    private javax.swing.JPanel customerpanel;
    private javax.swing.JPanel customerpanel2;
    private javax.swing.JLabel dashlabel;
    private javax.swing.JPanel dashpanel;
    private javax.swing.JPanel faqpanel2;
    private javax.swing.JLabel faqs4;
    private javax.swing.JLabel faqs5;
    private javax.swing.JLabel home2;
    private javax.swing.JPanel homepanel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel navpanel;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JPanel order;
    private javax.swing.JLabel orderlabel;
    private javax.swing.JPanel orderpanel;
    private javax.swing.JLabel prodlabel;
    private javax.swing.JTable recent_order;
    private javax.swing.JLabel reportlabel;
    private javax.swing.JPanel reportpanel;
    private javax.swing.JPanel salespanel;
    private javax.swing.JPanel salespanel2;
    private javax.swing.JLabel sallabel;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    private javax.swing.JLabel userlabel;
    private javax.swing.JPanel userpanel;
    private javax.swing.JLabel usn12;
    private javax.swing.JLabel usn13;
    // End of variables declaration//GEN-END:variables
}
