package admin;

import config.config;
import customer.customerDashboard;
import faqs.about;
import faqs.faqsDashboard;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import main.landingform;
import main.loginForm;
import net.proteanit.sql.DbUtils;
import session.session;
import shop.shop;

public class reportDashboard extends javax.swing.JFrame {

    private session userSession;
    private int selectedOrderId = -1;
    private String selectedStatus = "";

    Color navcolor = new Color(128, 70, 134);
    Color navcol = new Color(208, 176, 211);
    Color bodycol = new Color(255, 255, 255);
    Color panel = new Color(196, 132, 202);

    public reportDashboard() {
        initComponents();
        userSession = session.getInstance(); // ← Fix 1: init session FIRST

        if (!userSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(this, "You must login first!", "Access Denied", JOptionPane.ERROR_MESSAGE);
            new loginForm().setVisible(true);
            this.dispose();
            return;
        }

        loadAdminData();
        setupTableListener();
        displayData(); // ← Fix 1: call AFTER session is ready
    }

    private void loadAdminData() {
        usn12.setText(userSession.getUsername());
    }

    private void setupTableListener() {
        order.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = order.getSelectedRow();
                if (row >= 0) {
                    Object idObj = order.getValueAt(row, 0);
                    Object statusObj = order.getValueAt(row, 12); // ← Fix 2: was 8 (city), correct is 12 (status)
                    selectedOrderId = (idObj != null) ? Integer.parseInt(idObj.toString()) : -1;
                    selectedStatus = (statusObj != null) ? statusObj.toString() : "";

                    boolean isApproved = "Approved".equalsIgnoreCase(selectedStatus);
                    approve.setEnabled(!isApproved);
                    decline.setEnabled(isApproved);
                    printReceipt.setEnabled(isApproved);
                } else {
                    selectedOrderId = -1;
                    selectedStatus = "";
                    approve.setEnabled(false);
                    decline.setEnabled(false);
                    printReceipt.setEnabled(false);
                }
            }
        });
    }

    public void displayData() {
        displayData("");
    }

    public void displayData(String search) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = config.connectDB();

            if (search == null || search.isEmpty()) {
                ps = con.prepareStatement("SELECT * FROM tbl_order");
            } else {
                ps = con.prepareStatement(
                        "SELECT * FROM tbl_order WHERE pname LIKE ? OR fname LIKE ? OR lname LIKE ? OR status LIKE ?"
                );
                String val = "%" + search + "%";
                ps.setString(1, val);
                ps.setString(2, val);
                ps.setString(3, val);
                ps.setString(4, val);
            }

            rs = ps.executeQuery();
            order.setModel(DbUtils.resultSetToTableModel(rs));
            printReceipt.setEnabled(false);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error loading orders: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            // ← Always close in finally block
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ignored) {
            }
        }
    }

    private void approveOrder() {
        if (selectedOrderId < 0) {
            JOptionPane.showMessageDialog(this, "Please select an order first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("Approved".equalsIgnoreCase(selectedStatus)) {
            JOptionPane.showMessageDialog(this, "This order is already approved.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Approve order #" + selectedOrderId + "?", "Confirm Approve", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            updateOrderStatus(selectedOrderId, "Approved");
        }
    }

    private void declineOrder() {
        if (selectedOrderId < 0) {
            JOptionPane.showMessageDialog(this, "Please select an order first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if ("Declined".equalsIgnoreCase(selectedStatus)) {
            JOptionPane.showMessageDialog(this, "This order is already declined.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Decline order #" + selectedOrderId + "?", "Confirm Decline", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            updateOrderStatus(selectedOrderId, "Declined");
        }
    }

    private void updateOrderStatus(int orderId, String status) {

        try (Connection con = config.connectDB();
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE tbl_order SET status = ? WHERE o_id = ?")) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Order #" + orderId + " has been " + status + ".");

            selectedStatus = status;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Failed to update order: " + ex.getMessage());
            return;
        }
        displayData(txtSearch.getText().trim());

    }

    private void printReceipt() {
        if (selectedOrderId < 0) {
            JOptionPane.showMessageDialog(this, "Please select an order first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!"Approved".equalsIgnoreCase(selectedStatus)) {
            JOptionPane.showMessageDialog(this,
                    "Only approved orders can be printed.\nPlease approve the order first.",
                    "Not Allowed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ← Fix 4: finally block guarantees connection closes
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = config.connectDB();
            ps = con.prepareStatement(
                    "SELECT o_id, pname, price, quantity, total, "
                    + "fname, lname, pnumber, barangay, city, province, payment, status "
                    + "FROM tbl_order WHERE o_id = ?"
            );
            ps.setInt(1, selectedOrderId);
            rs = ps.executeQuery();

            if (rs.next()) {
                receipt rec = new receipt(
                        rs.getInt("o_id"),
                        rs.getString("pname"),
                        rs.getInt("price"),
                        rs.getInt("quantity"),
                        rs.getInt("total"),
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getString("pnumber"),
                        rs.getString("barangay"),
                        rs.getString("city"),
                        rs.getString("province"),
                        rs.getString("payment"),
                        rs.getString("status")
                );
                rec.setLocationRelativeTo(null);
                rec.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Order #" + selectedOrderId + " was not found.",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage(),
                    "DB Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException ignored) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ignored) {
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        order = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();
        searchpanel = new javax.swing.JPanel();
        search2 = new javax.swing.JLabel();
        printReceipt = new javax.swing.JPanel();
        search4 = new javax.swing.JLabel();
        decline = new javax.swing.JPanel();
        dec = new javax.swing.JLabel();
        approve = new javax.swing.JPanel();
        app = new javax.swing.JLabel();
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

        order.setModel(new javax.swing.table.DefaultTableModel(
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
        order.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                orderMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(order);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 280, 830, 320));

        txtSearch.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 3));
        txtSearch.setOpaque(false);
        txtSearch.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtSearchMouseClicked(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 180, 230, 40));

        searchpanel.setBackground(new java.awt.Color(196, 132, 202));
        searchpanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        searchpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                searchpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                searchpanelMouseExited(evt);
            }
        });
        searchpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        search2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        search2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        search2.setText("SEARCH");
        searchpanel.add(search2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 40));

        jPanel1.add(searchpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 180, 90, 40));

        printReceipt.setBackground(new java.awt.Color(196, 132, 202));
        printReceipt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        printReceipt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                printReceiptMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                printReceiptMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                printReceiptMouseExited(evt);
            }
        });
        printReceipt.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        search4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        search4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        search4.setText("PRINT RECEIPT");
        printReceipt.add(search4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 220, 40));

        jPanel1.add(printReceipt, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 630, 220, 40));

        decline.setBackground(new java.awt.Color(196, 132, 202));
        decline.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        decline.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                declineMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                declineMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                declineMouseExited(evt);
            }
        });
        decline.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dec.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        dec.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        dec.setText("DECLINE");
        decline.add(dec, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 140, 40));

        jPanel1.add(decline, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 180, 140, 40));

        approve.setBackground(new java.awt.Color(196, 132, 202));
        approve.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        approve.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                approveMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                approveMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                approveMouseExited(evt);
            }
        });
        approve.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        app.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        app.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        app.setText("APPROVE");
        approve.add(app, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 140, 40));

        jPanel1.add(approve, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 180, 140, 40));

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
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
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


    private void txtSearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtSearchMouseClicked
        displayData(txtSearch.getText().trim());
    }//GEN-LAST:event_txtSearchMouseClicked

    private void searchpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_searchpanelMouseClicked

    private void searchpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_searchpanelMouseEntered

    private void searchpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_searchpanelMouseExited

    private void orderMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderMouseClicked
        int row = order.getSelectedRow();
        if (row < 0) {
            return;
        }

        Object idObj = order.getValueAt(row, 0);
        Object statusObj = order.getValueAt(row, 12);
        selectedOrderId = (idObj != null) ? Integer.parseInt(idObj.toString()) : -1;
        selectedStatus = (statusObj != null) ? statusObj.toString() : "";

        boolean isApproved = "Approved".equalsIgnoreCase(selectedStatus);
        approve.setEnabled(!isApproved);
        decline.setEnabled(isApproved);
        printReceipt.setEnabled(isApproved);
    }//GEN-LAST:event_orderMouseClicked

    private void declineMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_declineMouseExited

    private void declineMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_declineMouseEntered

    private void declineMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseClicked
        declineOrder();
    }//GEN-LAST:event_declineMouseClicked

    private void printReceiptMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_printReceiptMouseClicked
        if (selectedOrderId < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select an order first.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!"Approved".equalsIgnoreCase(selectedStatus)) {
            JOptionPane.showMessageDialog(this, "You need to approve the order first before printing a receipt.",
                    "Approval Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        printReceipt();
    }//GEN-LAST:event_printReceiptMouseClicked

    private void approveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseClicked
        approveOrder();
    }//GEN-LAST:event_approveMouseClicked

    private void approveMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_approveMouseEntered

    private void approveMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_approveMouseExited

    private void printReceiptMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_printReceiptMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_printReceiptMouseExited

    private void printReceiptMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_printReceiptMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_printReceiptMouseEntered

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

    private void salespanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseClicked
        productDash pd = new productDash();
        pd.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_salespanelMouseClicked

    private void salespanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseEntered
        salespanel.setBackground(navcol);
    }//GEN-LAST:event_salespanelMouseEntered

    private void salespanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salespanelMouseExited
        salespanel.setBackground(navcolor);
    }//GEN-LAST:event_salespanelMouseExited

    private void orderpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseClicked
        order or = new order();
        or.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_orderpanelMouseClicked

    private void orderpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseEntered
        orderpanel.setBackground(navcol);
    }//GEN-LAST:event_orderpanelMouseEntered

    private void orderpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_orderpanelMouseExited
        orderpanel.setBackground(navcolor);
    }//GEN-LAST:event_orderpanelMouseExited

    private void reportpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseClicked
        reportDashboard rd = new reportDashboard();
        rd.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_reportpanelMouseClicked

    private void reportpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseEntered
        reportpanel.setBackground(navcol);
    }//GEN-LAST:event_reportpanelMouseEntered

    private void reportpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportpanelMouseExited
        reportpanel.setBackground(navcolor);
    }//GEN-LAST:event_reportpanelMouseExited

    private void customerpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseClicked
        customer cus = new customer();
        cus.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_customerpanelMouseClicked

    private void customerpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseEntered
        customerpanel.setBackground(navcol);
    }//GEN-LAST:event_customerpanelMouseEntered

    private void customerpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerpanelMouseExited
        customerpanel.setBackground(navcolor);
    }//GEN-LAST:event_customerpanelMouseExited

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        adminAccount aa = new adminAccount();
        aa.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Log Out", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            session.getInstance().logout();
            loginForm lf = new loginForm();
            lf.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_logoutMouseClicked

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

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new reportDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aboutpanel2;
    private javax.swing.JLabel account2;
    private javax.swing.JLabel app;
    private javax.swing.JPanel approve;
    private javax.swing.JLabel caption2;
    private javax.swing.JLabel customerlabel;
    private javax.swing.JPanel customerpanel;
    private javax.swing.JLabel dashlabel;
    private javax.swing.JPanel dashpanel;
    private javax.swing.JLabel dec;
    private javax.swing.JPanel decline;
    private javax.swing.JPanel faqpanel2;
    private javax.swing.JLabel faqs4;
    private javax.swing.JLabel faqs5;
    private javax.swing.JLabel home2;
    private javax.swing.JPanel homepanel2;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel navpanel;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JTable order;
    private javax.swing.JLabel orderlabel;
    private javax.swing.JPanel orderpanel;
    private javax.swing.JPanel printReceipt;
    private javax.swing.JLabel prodlabel;
    private javax.swing.JLabel reportlabel;
    private javax.swing.JPanel reportpanel;
    private javax.swing.JPanel salespanel;
    private javax.swing.JLabel search2;
    private javax.swing.JLabel search4;
    private javax.swing.JPanel searchpanel;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JLabel userlabel;
    private javax.swing.JPanel userpanel;
    private javax.swing.JLabel usn12;
    // End of variables declaration//GEN-END:variables
}
