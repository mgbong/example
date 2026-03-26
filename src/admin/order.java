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
import shop.shop;
import net.proteanit.sql.DbUtils;
import session.session;

public class order extends javax.swing.JFrame {

    private session userSession;
    private int selectedOrderId = -1;
    private String selectedStatus = "";

    public order() {
        initComponents();
        userSession = session.getInstance();

        if (!userSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(this, "You must login first!");
            new loginForm().setVisible(true);
            this.dispose();
            return;
        }

        setupTableListener();
        displayData();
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
                        "SELECT * FROM tbl_order WHERE pname LIKE ? OR fname LIKE ? OR lname LIKE ? OR status LIKE ?");
                String keyword = "%" + search + "%";
                ps.setString(1, keyword);
                ps.setString(2, keyword);
                ps.setString(3, keyword);
                ps.setString(4, keyword);
            }

            rs = ps.executeQuery();

            orders.setModel(DbUtils.resultSetToTableModel(rs));
            orders.clearSelection();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (ps != null) {
                    ps.close();
                }
            } catch (SQLException e) {
            }
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
            }
        }
    }

    private void setupTableListener() {
        orders.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = orders.getSelectedRow();

                if (row >= 0) {

                    Object idObj = orders.getValueAt(row, 0);
                    Object statusObj = orders.getValueAt(row, 12);

                    if (idObj != null) {
                        selectedOrderId = Integer.parseInt(idObj.toString());
                    } else {
                        selectedOrderId = -1;
                    }

                    if (statusObj != null) {
                        selectedStatus = statusObj.toString();
                    } else {
                        selectedStatus = "";
                    }

                } else {
                    selectedOrderId = -1;
                    selectedStatus = "";
                }
            }
        });
    }

    private void approveOrder() {
        if (selectedOrderId <= 0) {
            JOptionPane.showMessageDialog(this, "Select a valid order first.");
            return;
        }

        updateOrderStatus(selectedOrderId, "Approved");
    }

    private void declineOrder() {
        if (selectedOrderId <= 0) {
            JOptionPane.showMessageDialog(this, "Select a valid order first.");
            return;
        }

        updateOrderStatus(selectedOrderId, "Declined");
    }

    private void updateOrderStatus(int orderId, String status) {

        try (Connection con = config.connectDB();
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE tbl_order SET status = ? WHERE o_id = ?")) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Order #" + orderId + " updated to " + status);

            selectedStatus = status;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage());
            return;
        }

        displayData(search.getText().trim());
    }

    Color navcolor = new Color(128, 70, 134);
    Color navcol = new Color(208, 176, 211);
    Color bodycol = new Color(255, 255, 255);
    Color panel = new Color(196, 132, 202);

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        search = new javax.swing.JTextField();
        searchpanel = new javax.swing.JPanel();
        searchlabel = new javax.swing.JPanel();
        search1 = new javax.swing.JLabel();
        refreshpanel = new javax.swing.JPanel();
        refresh = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        orders = new javax.swing.JTable();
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
        decline = new javax.swing.JPanel();
        dec = new javax.swing.JLabel();
        approve = new javax.swing.JPanel();
        app = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(208, 176, 211));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(128, 70, 134));
        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Edwardian Script ITC", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Orders");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-290, 0, 860, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 140, 280, 50));

        search.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 3));
        search.setOpaque(false);
        search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchMouseClicked(evt);
            }
        });
        jPanel1.add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 220, 230, 40));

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

        searchlabel.setBackground(new java.awt.Color(255, 153, 51));
        searchlabel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        searchlabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchlabelMouseClicked(evt);
            }
        });
        searchlabel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        searchpanel.add(searchlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 140, 120, 40));

        search1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        search1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        search1.setText("SEARCH");
        searchpanel.add(search1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 40));

        jPanel1.add(searchpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 220, 90, 40));

        refreshpanel.setBackground(new java.awt.Color(196, 132, 202));
        refreshpanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        refreshpanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                refreshpanelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                refreshpanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                refreshpanelMouseExited(evt);
            }
        });
        refreshpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        refresh.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        refresh.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        refresh.setText("REFRESH");
        refreshpanel.add(refresh, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 120, 36));

        jPanel1.add(refreshpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 220, 120, 40));

        orders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(orders);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, 780, 360));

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

        jPanel1.add(decline, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 220, 140, 40));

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

        jPanel1.add(approve, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 220, 140, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 1200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 730, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void searchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchMouseClicked
        displayData(search.getText().trim());
    }//GEN-LAST:event_searchMouseClicked

    private void searchlabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchlabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_searchlabelMouseClicked

    private void searchpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseClicked
        String keyword = search.getText().trim();
        displayData(keyword);
    }//GEN-LAST:event_searchpanelMouseClicked

    private void searchpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseEntered
        searchpanel.setBackground(navcolor);
    }//GEN-LAST:event_searchpanelMouseEntered

    private void searchpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchpanelMouseExited
        searchpanel.setBackground(panel);
    }//GEN-LAST:event_searchpanelMouseExited

    private void refreshpanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshpanelMouseClicked
        displayData();
    }//GEN-LAST:event_refreshpanelMouseClicked

    private void refreshpanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshpanelMouseEntered
        refreshpanel.setBackground(navcolor);
    }//GEN-LAST:event_refreshpanelMouseEntered

    private void refreshpanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_refreshpanelMouseExited
        refreshpanel.setBackground(panel);
    }//GEN-LAST:event_refreshpanelMouseExited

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

    private void declineMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseClicked
        declineOrder();
    }//GEN-LAST:event_declineMouseClicked

    private void declineMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_declineMouseEntered

    private void declineMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_declineMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_declineMouseExited

    private void approveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseClicked
        approveOrder();
    }//GEN-LAST:event_approveMouseClicked

    private void approveMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_approveMouseEntered

    private void approveMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approveMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_approveMouseExited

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
            java.util.logging.Logger.getLogger(order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new order().setVisible(false);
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
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel navpanel;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JLabel orderlabel;
    private javax.swing.JPanel orderpanel;
    private javax.swing.JTable orders;
    private javax.swing.JLabel prodlabel;
    private javax.swing.JLabel refresh;
    private javax.swing.JPanel refreshpanel;
    private javax.swing.JLabel reportlabel;
    private javax.swing.JPanel reportpanel;
    private javax.swing.JPanel salespanel;
    private javax.swing.JTextField search;
    private javax.swing.JLabel search1;
    private javax.swing.JPanel searchlabel;
    private javax.swing.JPanel searchpanel;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    private javax.swing.JLabel userlabel;
    private javax.swing.JPanel userpanel;
    private javax.swing.JLabel usn12;
    // End of variables declaration//GEN-END:variables
}
