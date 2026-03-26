package main;

import admin.adminDashboard;
import admin.order;
import admin.userTable;
import config.config;
import customer.customerDashboard;
import main.landingform;
import main.loginForm;
import shop.shop;
import net.proteanit.sql.DbUtils;
import session.session;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class report extends javax.swing.JFrame {

    private session userSession;

    Color navcolor = new Color(128, 70, 134);
    Color navcol   = new Color(208, 176, 211);
    Color bodycol  = new Color(255, 255, 255);
    Color panel    = new Color(196, 132, 202);

    static final Color P900 = new Color(0x2d1b4e);
    static final Color P800 = new Color(0x3d2464);
    static final Color P700 = new Color(0x5b3584);
    static final Color P600 = new Color(0x7b4fa6);
    static final Color P500 = new Color(0x9b6ec8);
    static final Color P200 = new Color(0xe4d4f4);
    static final Color P100 = new Color(0xf3ecfb);

    private JTable            ordersTable;   // same role as orders in order.java
    private DefaultTableModel ordersModel;
    private JTextField        searchField;

    // stat card value labels
    private JLabel lblCount, lblGross, lblNet, lblDisc;

    // receipt card panel – rebuilt every time a row is selected
    private JPanel receiptCardPanel;

    // left list in receipt panel
    private JList<Integer>         txnList;
    private DefaultListModel<Integer> listModel;

    // remember first column name so we can re-query by it
    private String firstColName = null;

    // auto-refresh
    private javax.swing.Timer refreshTimer;

    // 
    public report() {
        buildUI();

        userSession = session.getInstance();
        if (!userSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(this,
                "You must login first!", "Access Denied",
                JOptionPane.ERROR_MESSAGE);
            new loginForm().setVisible(true);
            dispose();
            return;
        }

        displayData("");

        // auto-refresh every 15 s so new orders from order.java show up
        refreshTimer = new javax.swing.Timer(15_000, e -> {
            String q = searchField.getText().trim();
            displayData(q.equals("Search orders…") ? "" : q);
        });
        refreshTimer.start();

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) {
                if (refreshTimer != null) refreshTimer.stop();
            }
        });
    }

   
    public void displayData() { displayData(""); }

    public void displayData(String search) {
        try {
            config conn = new config();
            ResultSet rs;
            if (search == null || search.isEmpty()) {
                rs = conn.getData("SELECT * FROM tbl_order");
            } else {
                rs = conn.getData(
                    "SELECT * FROM tbl_order WHERE pname LIKE '%" + search + "%'");
            }

            // grab column names from metadata BEFORE DbUtils consumes the ResultSet
            ResultSetMetaData meta = rs.getMetaData();
            int colCount = meta.getColumnCount();
            firstColName = colCount > 0 ? meta.getColumnName(1) : null;

            // fill table exactly as order.java does
            ordersModel = (DefaultTableModel) DbUtils.resultSetToTableModel(rs);
            ordersTable.setModel(ordersModel);
            applyTableStyle();

            // update stat cards
            loadStats();

            // rebuild the left list (one entry per row)
            listModel.clear();
            for (int i = 0; i < ordersModel.getRowCount(); i++) listModel.addElement(i);

            // auto-select first row
            if (ordersModel.getRowCount() > 0) {
                ordersTable.setRowSelectionInterval(0, 0);
                buildReceiptForRow(0);
            } else {
                buildEmptyReceipt();
            }

        } catch (SQLException ex) {
            System.out.println("Report error: " + ex.getMessage());
        }
    }

   
    private void loadStats() {
        try {
            config conn = new config();

            // total rows
            ResultSet r1 = conn.getData("SELECT COUNT(*) AS cnt FROM tbl_order");
            int count = r1.next() ? r1.getInt("cnt") : 0;
            r1.close();

            // find numeric columns via ResultSetMetaData and sum them
            ResultSet r2  = conn.getData("SELECT * FROM tbl_order LIMIT 1");
            ResultSetMetaData m = r2.getMetaData();
            double gross = 0, disc = 0;
            for (int c = 1; c <= m.getColumnCount(); c++) {
                String type = m.getColumnTypeName(c).toUpperCase();
                String name = m.getColumnName(c).toLowerCase();
                boolean isNumeric = type.contains("INT") || type.contains("DECIMAL")
                    || type.contains("FLOAT") || type.contains("DOUBLE")
                    || type.contains("NUMERIC") || type.contains("REAL")
                    || type.contains("NUMBER");
                if (!isNumeric) continue;

                // pick the most likely "total" column
                if (name.contains("total") || name.contains("amount")) {
                    ResultSet rs = conn.getData(
                        "SELECT SUM(" + m.getColumnName(c) + ") AS s FROM tbl_order");
                    if (rs.next()) gross = rs.getDouble("s");
                    rs.close();
                }
                // pick the most likely "discount" column
                if (name.contains("disc")) {
                    ResultSet rs = conn.getData(
                        "SELECT SUM(" + m.getColumnName(c) + ") AS s FROM tbl_order");
                    if (rs.next()) disc = rs.getDouble("s");
                    rs.close();
                }
            }
            r2.close();

            if (lblCount != null) lblCount.setText(String.valueOf(count));
            if (lblGross != null) lblGross.setText("₱" + money(gross));
            if (lblNet   != null) lblNet.setText  ("₱" + money(gross - disc));
            if (lblDisc  != null) lblDisc.setText ("₱" + money(disc));

        } catch (SQLException ex) {
            System.out.println("Stats error: " + ex.getMessage());
        }
    }

    
    private void buildReceiptForRow(int rowIndex) {
        if (ordersModel == null || rowIndex < 0
                || rowIndex >= ordersModel.getRowCount()) {
            buildEmptyReceipt();
            return;
        }

        // get the value of the first column (usually the primary key) for WHERE
        Object keyVal = ordersModel.getValueAt(rowIndex, 0);
        if (keyVal == null || firstColName == null) {
            buildReceiptFromModel(rowIndex, null);
            return;
        }

        // re-query the exact row so we get real typed data
        try {
            config conn = new config();
            ResultSet rs = conn.getData(
                "SELECT * FROM tbl_order WHERE " + firstColName
                + " = '" + keyVal.toString() + "'");

            if (rs.next()) {
                ResultSetMetaData meta = rs.getMetaData();
                List<String[]> fields = new ArrayList<>();
                for (int c = 1; c <= meta.getColumnCount(); c++) {
                    String colName = meta.getColumnName(c);
                    String colVal  = rs.getString(c);
                    fields.add(new String[]{ colName, colVal == null ? "—" : colVal });
                }
                rs.close();
                renderReceipt(fields);
            } else {
                rs.close();
                // fallback: build from table model
                buildReceiptFromModel(rowIndex, null);
            }

        } catch (SQLException ex) {
            System.out.println("Receipt query error: " + ex.getMessage());
            buildReceiptFromModel(rowIndex, null);
        }
    }

    /** Fallback: build receipt directly from the in-memory table model row. */
    private void buildReceiptFromModel(int rowIndex, Object unused) {
        if (ordersModel == null) { buildEmptyReceipt(); return; }
        List<String[]> fields = new ArrayList<>();
        for (int c = 0; c < ordersModel.getColumnCount(); c++) {
            Object v = ordersModel.getValueAt(rowIndex, c);
            fields.add(new String[]{
                ordersModel.getColumnName(c),
                v == null ? "—" : v.toString()
            });
        }
        renderReceipt(fields);
    }

    /**
     * Renders the receipt card using only the real column names + values
     * that came back from the database. Nothing is assumed or invented.
     */
    private void renderReceipt(List<String[]> fields) {
        receiptCardPanel.removeAll();
        receiptCardPanel.setLayout(new BoxLayout(receiptCardPanel, BoxLayout.Y_AXIS));

        JPanel header = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, P900, getWidth(), getHeight(), P700));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel sub1 = mkLbl("OFFICIAL RECEIPT", 9, Font.BOLD,
            new Color(255, 255, 255, 170));
        sub1.setAlignmentX(CENTER_ALIGNMENT);

        JLabel brand = new JLabel("Pawcare");
        brand.setFont(new Font("Edwardian Script ITC", Font.BOLD, 28));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(CENTER_ALIGNMENT);

        JLabel sub2 = mkLbl("Pet Accessory Shop", 10, Font.PLAIN,
            new Color(255, 255, 255, 160));
        sub2.setAlignmentX(CENTER_ALIGNMENT);

        String idVal = fields.isEmpty() ? "—" : fields.get(0)[1];
        JLabel idBadge = mkLbl(fields.isEmpty() ? "—"
            : fields.get(0)[0].toUpperCase() + ": " + idVal,
            12, Font.BOLD, Color.WHITE);
        idBadge.setAlignmentX(CENTER_ALIGNMENT);
        idBadge.setBorder(new CompoundBorder(
            new RoundBorder(new Color(255, 255, 255, 60), 6),
            BorderFactory.createEmptyBorder(4, 16, 4, 16)));

        header.add(sub1);
        header.add(Box.createVerticalStrut(4));
        header.add(brand);
        header.add(sub2);
        header.add(Box.createVerticalStrut(10));
        header.add(idBadge);
        receiptCardPanel.add(header);

        // ── fields grid — every real column from the DB ───────────────
        JPanel grid = new JPanel(new GridLayout(0, 2, 12, 8));
        grid.setBackground(Color.WHITE);
        grid.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xdddddd)),
            BorderFactory.createEmptyBorder(14, 20, 14, 20)));

        for (String[] field : fields) {
            JPanel cell = new JPanel();
            cell.setOpaque(false);
            cell.setLayout(new BoxLayout(cell, BoxLayout.Y_AXIS));
            // column name as label
            cell.add(mkLbl(field[0].toUpperCase(), 9, Font.BOLD,
                new Color(0xaaaaaa)));
            // column value
            cell.add(mkLbl(field[1], 12, Font.BOLD, P900));
            grid.add(cell);
        }
        receiptCardPanel.add(grid);

        JPanel footer = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, P200, getWidth(), getHeight(), P100));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        footer.setOpaque(false);
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        JLabel thx  = mkLbl("Thank you for shopping at Pawcare! 🐾",
            11, Font.BOLD, P700);
        thx.setAlignmentX(CENTER_ALIGNMENT);
        JLabel hint = mkLbl("Keep this receipt for warranty & returns.",
            10, Font.PLAIN, P500);
        hint.setAlignmentX(CENTER_ALIGNMENT);
        footer.add(thx);
        footer.add(Box.createVerticalStrut(2));
        footer.add(hint);
        receiptCardPanel.add(footer);

        receiptCardPanel.revalidate();
        receiptCardPanel.repaint();
    }

    private void buildEmptyReceipt() {
        receiptCardPanel.removeAll();
        JLabel empty = mkLbl("Select an order to view receipt.",
            12, Font.PLAIN, new Color(255, 255, 255, 120));
        empty.setAlignmentX(CENTER_ALIGNMENT);
        receiptCardPanel.add(Box.createVerticalGlue());
        receiptCardPanel.add(empty);
        receiptCardPanel.add(Box.createVerticalGlue());
        receiptCardPanel.revalidate();
        receiptCardPanel.repaint();
    }

   
    private void buildUI() {
        setTitle("Pawcare – Reports");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 730);
        setMinimumSize(new Dimension(1100, 680));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(buildTopNav(),  BorderLayout.NORTH);
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(P100);
        body.add(buildSidebar(), BorderLayout.WEST);
        body.add(buildContent(), BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);
    }

    private JPanel buildTopNav() {
        JPanel nav = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(bodycol); g.fillRect(0, 0, getWidth(), getHeight());
                g.setColor(navcol);  g.drawLine(0, getHeight()-1, getWidth(), getHeight()-1);
            }
        };
        nav.setOpaque(false);
        nav.setPreferredSize(new Dimension(0, 60));
        nav.setBorder(BorderFactory.createEmptyBorder(0, 32, 0, 32));

        JLabel logo = new JLabel("Pawcare");
        logo.setFont(new Font("Edwardian Script ITC", Font.BOLD, 36));
        logo.setForeground(navcolor);
        nav.add(logo, BorderLayout.WEST);

        JPanel links = new JPanel(new FlowLayout(FlowLayout.CENTER, 28, 0));
        links.setOpaque(false);
        String[] items = {"HOME", "SHOP", "BLOGS", "FAQS", "ABOUT"};
        for (String item : items) {
            JLabel l = mkLbl(item, 0, Font.BOLD, navcolor);
            l.setFont(new Font("Gabriola", Font.BOLD, 20));
            l.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            wireNavLink(l, item);
            links.add(l);
        }
        nav.add(links, BorderLayout.CENTER);

        JLabel acc = new JLabel("👤");
        acc.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        acc.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        acc.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { handleAccount(); }
        });
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 14));
        right.setOpaque(false); right.add(acc);
        nav.add(right, BorderLayout.EAST);
        return nav;
    }

    private JPanel buildSidebar() {
        JPanel sb = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, navcolor,
                    0, getHeight(), new Color(0x2d1b4e)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        sb.setPreferredSize(new Dimension(280, 0));
        sb.setLayout(new BoxLayout(sb, BoxLayout.Y_AXIS));

        // avatar / username
        JLabel av = new JLabel("👤");
        av.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        av.setPreferredSize(new Dimension(70, 70));
        av.setMaximumSize(new Dimension(70, 70));
        av.setHorizontalAlignment(SwingConstants.CENTER);
        av.setAlignmentX(Component.CENTER_ALIGNMENT);
        av.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        av.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { handleAccount(); }
        });

        String uname = (userSession != null) ? userSession.getUsername() : "";
        JLabel unLbl = mkLbl(uname, 14, Font.BOLD, Color.WHITE);
        unLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel avWrap = new JPanel(); avWrap.setOpaque(false);
        avWrap.setLayout(new BoxLayout(avWrap, BoxLayout.Y_AXIS));
        avWrap.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        avWrap.add(av); avWrap.add(Box.createVerticalStrut(6)); avWrap.add(unLbl);
        JPanel avSec = new JPanel(new FlowLayout(FlowLayout.CENTER));
        avSec.setOpaque(false); avSec.add(avWrap);
        sb.add(avSec);
        sb.add(mkDivider());

        // Main section
        sb.add(mkSectionLbl("Main"));
        sb.add(mkSideItem("DASHBOARD",  false, () -> { new adminDashboard().setVisible(true); dispose(); }));
        sb.add(mkSideItem("TOTAL SALES",false, null));
        sb.add(mkSideItem("ORDERS",     false, () -> { new order().setVisible(true); dispose(); }));
        sb.add(Box.createVerticalStrut(4)); sb.add(mkDivider());

        // Manage section
        sb.add(mkSectionLbl("Manage"));
        sb.add(mkSideItem("CUSTOMER", false, null));
        sb.add(mkSideItem("REPORTS",  true,  null));   // ← active
        sb.add(mkSideItem("USERS",    false, () -> { new userTable().setVisible(true); dispose(); }));
        sb.add(Box.createVerticalGlue());
        return sb;
    }

    private JPanel buildContent() {
        JPanel c = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, P200, getWidth(), getHeight(), P100));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        c.setLayout(new BorderLayout());
        c.setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));

        // page title
        JPanel tb = new JPanel(); tb.setOpaque(false);
        tb.setLayout(new BoxLayout(tb, BoxLayout.Y_AXIS));
        tb.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));
        tb.add(mkLbl("PAWCARE SYSTEM", 9,  Font.BOLD,  P500));
        JLabel ttl = mkLbl("Reports",  22, Font.BOLD,  P900);
        ttl.setFont(new Font("Georgia", Font.BOLD, 22));
        tb.add(ttl);
        c.add(tb, BorderLayout.NORTH);

        // two stacked panels
        JPanel panels = new JPanel(); panels.setOpaque(false);
        panels.setLayout(new BoxLayout(panels, BoxLayout.Y_AXIS));
        panels.add(buildOrdersPanel());
        panels.add(Box.createVerticalStrut(18));
        panels.add(buildReceiptPanel());

        JScrollPane sc = new JScrollPane(panels);
        sc.setOpaque(false); sc.getViewport().setOpaque(false);
        sc.setBorder(null); sc.getVerticalScrollBar().setUnitIncrement(16);
        c.add(sc, BorderLayout.CENTER);
        return c;
    }

    // ═════════════════════════════════════════════════════════════════
    //  PANEL 1 — ORDERS TABLE  (same data as order.java)
    // ═════════════════════════════════════════════════════════════════
    private JPanel buildOrdersPanel() {
        JPanel outer = new RoundPanel(16, P700);
        outer.setLayout(new BorderLayout());
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 460));
        outer.add(mkPanelHeader("📋", "Orders Report", "Live data from tbl_order"),
            BorderLayout.NORTH);

        // stat cards
        JPanel stats = new JPanel(new GridLayout(1, 4, 10, 0));
        stats.setOpaque(false);
        stats.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 20));
        lblCount = mkStatCard(stats, "Total Orders", "0",     "🧾");
        lblGross = mkStatCard(stats, "Gross Sales",  "₱0.00", "💰");
        lblNet   = mkStatCard(stats, "Net Sales",    "₱0.00", "📈");
        lblDisc  = mkStatCard(stats, "Discounts",    "₱0.00", "🏷️");

        // toolbar: search + buttons
        JPanel toolbar = new JPanel(new BorderLayout(8, 0));
        toolbar.setOpaque(false);
        toolbar.setBorder(BorderFactory.createEmptyBorder(4, 20, 10, 20));

        searchField = mkSearchField();
        searchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                public void insertUpdate (javax.swing.event.DocumentEvent e) { doSearch(); }
                public void removeUpdate (javax.swing.event.DocumentEvent e) { doSearch(); }
                public void changedUpdate(javax.swing.event.DocumentEvent e) {}
            });

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        btns.setOpaque(false);
        btns.add(mkBtn("🔄 Refresh", true,  () -> displayData("")));
        btns.add(mkBtn("🖨️ Print",   false, null));
        btns.add(mkBtn("📊 Export",  false, null));
        toolbar.add(searchField, BorderLayout.CENTER);
        toolbar.add(btns,        BorderLayout.EAST);

        // table — model set by DbUtils, no columns predefined
        ordersModel = new DefaultTableModel();
        ordersTable = new JTable(ordersModel);
        applyTableStyle();

        JScrollPane tsc = mkScroll(ordersTable);
        tsc.setBorder(BorderFactory.createMatteBorder(
            1, 0, 0, 0, new Color(255, 255, 255, 25)));

        JPanel body = new JPanel(); body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(stats); body.add(toolbar); body.add(tsc);
        outer.add(body, BorderLayout.CENTER);
        return outer;
    }

    private void doSearch() {
        String q = searchField.getText().trim();
        displayData(q.equals("Search orders…") ? "" : q);
    }

    // ═════════════════════════════════════════════════════════════════
    //  PANEL 2 — RECEIPT  (100 % dynamic from DB)
    // ═════════════════════════════════════════════════════════════════
    private JPanel buildReceiptPanel() {
        JPanel outer = new RoundPanel(16, P700);
        outer.setLayout(new BorderLayout());
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 540));

        JPanel hdr = mkPanelHeader("🧾", "Receipt",
            "Select any order row to view its full receipt");
        JPanel hBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        hBtns.setOpaque(false);
        hBtns.add(mkBtn("🖨️ Print Receipt", true,  null));
        hBtns.add(mkBtn("📄 Export PDF",    false, null));
        hdr.add(hBtns, BorderLayout.EAST);
        outer.add(hdr, BorderLayout.NORTH);

        // left list + right receipt card
        JPanel body = new JPanel(new BorderLayout());
        body.setOpaque(false);
        body.add(buildOrderList(),   BorderLayout.WEST);
        body.add(buildReceiptRight(),BorderLayout.CENTER);
        outer.add(body, BorderLayout.CENTER);
        return outer;
    }

    // left: one entry per order row, labels come from model at paint time
    private JPanel buildOrderList() {
        JPanel lp = new JPanel(new BorderLayout());
        lp.setOpaque(false);
        lp.setPreferredSize(new Dimension(220, 0));
        lp.setBorder(BorderFactory.createMatteBorder(
            0, 0, 0, 1, new Color(255, 255, 255, 30)));

        JLabel title = mkLbl("Orders", 10, Font.BOLD,
            new Color(255, 255, 255, 130));
        title.setBorder(BorderFactory.createEmptyBorder(12, 16, 8, 16));
        lp.add(title, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        txnList   = new JList<>(listModel);
        txnList.setOpaque(false);
        txnList.setBackground(new Color(0, 0, 0, 0));
        txnList.setFixedCellHeight(52);
        txnList.setSelectionBackground(new Color(255, 255, 255, 45));
        txnList.setCellRenderer(new OrderListRenderer());

        txnList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int i = txnList.getSelectedIndex();
                if (i >= 0) {
                    if (i < ordersTable.getRowCount())
                        ordersTable.setRowSelectionInterval(i, i);
                    buildReceiptForRow(i);
                }
            }
        });
        lp.add(mkScroll(txnList), BorderLayout.CENTER);
        return lp;
    }

    // right: scrollable receipt card placeholder rebuilt on selection
    private JPanel buildReceiptRight() {
        JPanel rp = new JPanel(new BorderLayout());
        rp.setOpaque(false);
        rp.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        receiptCardPanel = new JPanel();
        receiptCardPanel.setOpaque(false);
        receiptCardPanel.setLayout(new BoxLayout(receiptCardPanel, BoxLayout.Y_AXIS));

        JScrollPane sc = new JScrollPane(receiptCardPanel);
        sc.setOpaque(false); sc.getViewport().setOpaque(false); sc.setBorder(null);
        rp.add(sc, BorderLayout.CENTER);

        JPanel ab = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        ab.setOpaque(false);
        ab.add(mkBtn("🖨️ Print Receipt", true,  null));
        ab.add(mkBtn("📄 Download PDF",   false, null));
        ab.add(mkBtn("↩️ Process Refund", false, null));
        rp.add(ab, BorderLayout.SOUTH);
        return rp;
    }

    // ─────────────────────────────────────────────────────────────────
    //  NAVIGATION — mirrors order.java
    // ─────────────────────────────────────────────────────────────────
    private void handleAccount() {
        session ses = session.getInstance();
        if (!ses.isLoggedIn()) { new loginForm().setVisible(true); dispose(); return; }
        String type = ses.getUserType();
        if (type == null) { new loginForm().setVisible(true); dispose(); return; }
        switch (type.toLowerCase()) {
            case "admin":    new adminDashboard().setVisible(true);   break;
            case "customer": new customerDashboard().setVisible(true); break;
            default:         new loginForm().setVisible(true);         break;
        }
        dispose();
    }

    private void wireNavLink(JLabel l, String name) {
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                switch (name) {
                    case "HOME": new landingform().setVisible(true); dispose(); break;
                    case "SHOP": new shop().setVisible(true);        dispose(); break;
                    default: break;
                }
            }
            @Override public void mouseEntered(MouseEvent e) { l.setForeground(P800); }
            @Override public void mouseExited (MouseEvent e) { l.setForeground(navcolor); }
        });
    }

    // ─────────────────────────────────────────────────────────────────
    //  TABLE STYLE — re-applied after DbUtils replaces the model
    // ─────────────────────────────────────────────────────────────────
    private void applyTableStyle() {
        ordersTable.setOpaque(false);
        ordersTable.setBackground(new Color(0, 0, 0, 0));
        ordersTable.setForeground(Color.WHITE);
        ordersTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        ordersTable.setRowHeight(30);
        ordersTable.setGridColor(new Color(255, 255, 255, 18));
        ordersTable.setShowVerticalLines(false);
        ordersTable.setSelectionBackground(new Color(255, 255, 255, 50));
        ordersTable.setSelectionForeground(Color.WHITE);
        ordersTable.getTableHeader().setBackground(new Color(0, 0, 0, 80));
        ordersTable.getTableHeader().setForeground(new Color(255, 255, 255, 180));
        ordersTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 11));
        ordersTable.getTableHeader().setReorderingAllowed(false);
        ordersTable.setDefaultRenderer(Object.class, new AlternatingRenderer());

        // re-wire row selection listener each time model is replaced
        ordersTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = ordersTable.getSelectedRow();
                if (row >= 0) {
                    txnList.setSelectedIndex(row);
                    buildReceiptForRow(row);
                }
            }
        });
    }

    // ─────────────────────────────────────────────────────────────────
    //  WIDGET HELPERS
    // ─────────────────────────────────────────────────────────────────
    private JPanel mkPanelHeader(String icon, String title, String sub) {
        JPanel h = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, P900, getWidth(), 0, P800));
                g2.fillRect(0, 0, getWidth(), getHeight()); g2.dispose();
            }
        };
        h.setOpaque(false);
        h.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        JPanel texts = new JPanel(); texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        JLabel t = mkLbl(title, 14, Font.BOLD, Color.WHITE);
        t.setFont(new Font("Georgia", Font.BOLD, 14));
        texts.add(t);
        texts.add(mkLbl(sub, 10, Font.PLAIN, new Color(255, 255, 255, 140)));
        left.add(mkLbl(icon, 16, Font.PLAIN, Color.WHITE));
        left.add(texts);
        h.add(left, BorderLayout.WEST);
        return h;
    }

    private JTextField mkSearchField() {
        JTextField tf = new JTextField("Search orders…") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose(); super.paintComponent(g);
            }
        };
        tf.setOpaque(false);
        tf.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        tf.setFont(new Font("Tahoma", Font.PLAIN, 12));
        tf.setForeground(new Color(255, 255, 255, 120));
        tf.setCaretColor(Color.WHITE);
        tf.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (tf.getText().equals("Search orders…")) {
                    tf.setText(""); tf.setForeground(Color.WHITE); }
            }
            @Override public void focusLost(FocusEvent e) {
                if (tf.getText().isEmpty()) {
                    tf.setText("Search orders…");
                    tf.setForeground(new Color(255, 255, 255, 120)); }
            }
        });
        return tf;
    }

    private JLabel mkStatCard(JPanel parent, String label, String val, String icon) {
        JPanel card = new RoundPanel(10, new Color(255, 255, 255, 30));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel l = mkLbl(label.toUpperCase(), 9, Font.BOLD,
            new Color(255, 255, 255, 165));
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        JLabel v = mkLbl(val, 18, Font.BOLD, Color.WHITE);
        v.setFont(new Font("Georgia", Font.BOLD, 18));
        card.add(l); card.add(v);
        card.add(mkLbl(icon, 16, Font.PLAIN, new Color(255, 255, 255, 170)));
        parent.add(card);
        return v;
    }

    private JButton mkBtn(String text, boolean primary, Runnable action) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(primary
                    ? new Color(255, 255, 255, 45)
                    : new Color(255, 255, 255, 20));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose(); super.paintComponent(g);
            }
        };
        b.setFont(new Font("Tahoma", primary ? Font.BOLD : Font.PLAIN, 11));
        b.setForeground(Color.WHITE); b.setContentAreaFilled(false);
        b.setBorderPainted(false); b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (action != null) b.addActionListener(e -> action.run());
        return b;
    }

    private JScrollPane mkScroll(Component c) {
        JScrollPane sc = new JScrollPane(c);
        sc.setOpaque(false); sc.getViewport().setOpaque(false);
        sc.setBorder(null); sc.getVerticalScrollBar().setUnitIncrement(16);
        return sc;
    }

    private JSeparator mkDivider() {
        JSeparator s = new JSeparator();
        s.setForeground(new Color(255, 255, 255, 25));
        s.setBackground(new Color(255, 255, 255, 25));
        s.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return s;
    }

    private JLabel mkSectionLbl(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Tahoma", Font.PLAIN, 14));
        l.setForeground(new Color(255, 255, 255, 90));
        l.setBorder(BorderFactory.createEmptyBorder(12, 20, 6, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JPanel mkSideItem(String text, boolean active, Runnable action) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 8)) {
            @Override protected void paintComponent(Graphics g) {
                if (active) {
                    g.setColor(new Color(255, 255, 255, 40));
                    g.fillRect(0, 0, getWidth(), getHeight());
                    g.setColor(Color.WHITE); g.fillRect(0, 0, 3, getHeight());
                }
                super.paintComponent(g);
            }
        };
        item.setOpaque(false);
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        item.add(mkLbl(text, 13, Font.BOLD,
            active ? Color.WHITE : new Color(255, 255, 255, 150)));
        item.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (action != null) action.run(); }
            @Override public void mouseEntered(MouseEvent e) {
                if (!active) item.setBackground(navcol); }
            @Override public void mouseExited(MouseEvent e)  {
                if (!active) item.setBackground(new Color(0, 0, 0, 0)); }
        });
        return item;
    }

    private JLabel mkLbl(String t, int sz, int style, Color c) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Tahoma", style, sz));
        l.setForeground(c);
        return l;
    }

    private String money(double v) { return String.format("%,.2f", v); }

    // ═════════════════════════════════════════════════════════════════
    //  INNER RENDERERS
    // ═════════════════════════════════════════════════════════════════

    /** Alternating-row renderer — no column-specific logic. */
    class AlternatingRenderer extends DefaultTableCellRenderer {
        @Override public Component getTableCellRendererComponent(
                JTable t, Object v, boolean sel, boolean foc, int row, int col) {
            super.getTableCellRendererComponent(t, v, sel, foc, row, col);
            setBackground(row % 2 == 0
                ? new Color(255, 255, 255, 15)
                : new Color(255, 255, 255, 8));
            setForeground(Color.WHITE);
            setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
            setOpaque(true);
            return this;
        }
    }

    /**
     * Order list renderer — reads column values directly from ordersModel
     * at paint time so it works with any table schema.
     * Shows: first column value on line 1, second column on line 2.
     */
    class OrderListRenderer extends JPanel implements ListCellRenderer<Integer> {
        private final JLabel line1 = new JLabel();
        private final JLabel line2 = new JLabel();

        OrderListRenderer() {
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
            line1.setFont(new Font("Tahoma", Font.BOLD,  11));
            line2.setFont(new Font("Tahoma", Font.PLAIN, 10));
        }

        @Override public Component getListCellRendererComponent(
                JList<? extends Integer> list, Integer rowIdx,
                int cellIdx, boolean sel, boolean foc) {

            if (ordersModel != null && rowIdx < ordersModel.getRowCount()) {
                Object v0 = ordersModel.getValueAt(rowIdx, 0);
                Object v1 = ordersModel.getColumnCount() > 1
                    ? ordersModel.getValueAt(rowIdx, 1) : null;
                line1.setText(v0 == null ? "" : v0.toString());
                line2.setText(v1 == null ? "" : v1.toString());
            } else {
                line1.setText("Row " + (rowIdx + 1));
                line2.setText("");
            }

            line1.setForeground(sel ? Color.WHITE : new Color(255, 255, 255, 220));
            line2.setForeground(sel ? new Color(255,255,255,180) : new Color(255,255,255,100));
            setBackground(sel ? new Color(255, 255, 255, 45) : new Color(0, 0, 0, 0));
            setOpaque(true);
            setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(0, sel ? 3 : 0, 0, 0, Color.WHITE),
                BorderFactory.createEmptyBorder(8, sel ? 11 : 14, 8, 14)));

            removeAll(); add(line1); add(line2);
            return this;
        }
    }

    // ═════════════════════════════════════════════════════════════════
    //  ROUNDED HELPERS
    // ═════════════════════════════════════════════════════════════════
    static class RoundPanel extends JPanel {
        private final int r; private final Color bg;
        RoundPanel(int r, Color bg) { this.r = r; this.bg = bg; setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), r * 2, r * 2);
            g2.dispose();
        }
    }

    static class RoundBorder extends AbstractBorder {
        private final Color c; private final int r;
        RoundBorder(Color c, int r) { this.c = c; this.r = r; }
        @Override public void paintBorder(Component comp, Graphics g,
                int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(c); g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x, y, w - 1, h - 1, r * 2, r * 2);
            g2.dispose();
        }
    }

    // ═════════════════════════════════════════════════════════════════
    //  MAIN
    // ═════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new report().setVisible(true));
    }
}