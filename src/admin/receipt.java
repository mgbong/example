package admin;

import customer.customerDashboard;
import faqs.about;
import faqs.faqsDashboard;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import main.landingform;
import main.loginForm;
import session.session;
import shop.shop;

public class receipt extends javax.swing.JFrame {

    private int orderId;
    private String pname, fname, lname, pnumber;
    private String barangay, city, province, payment, status;
    private int price, quantity, total;

    private BufferedImage baseImage;

    private static final Color C_TEXT = new Color(55, 20, 75);
    private static final Color C_DIVIDER = new Color(180, 140, 190);
    Color navcolor = new Color(128, 70, 134);
    Color navcol = new Color(208, 176, 211);
    Color bodycol = new Color(255, 255, 255);

    public receipt() {
        this(-1, "", 0, 0, 0, "", "", "", "", "", "", "", "");
    }

    public receipt(int orderId, String pname, int price, int quantity, int total,
            String fname, String lname, String pnumber,
            String barangay, String city, String province,
            String payment, String status) {

        this.orderId = orderId;
        this.pname = safe(pname);
        this.price = price;
        this.quantity = quantity;
        this.total = total;
        this.fname = safe(fname);
        this.lname = safe(lname);
        this.pnumber = safe(pnumber);
        this.barangay = safe(barangay);
        this.city = safe(city);
        this.province = safe(province);
        this.payment = safe(payment);
        this.status = safe(status);

        initComponents();
        loadReceiptImage();

        javax.swing.SwingUtilities.invokeLater(this::downloadPdf);
    }

    private static String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
    }

    private void loadReceiptImage() {
        try {
            java.net.URL u = getClass().getResource("/receipt.png");
            if (u != null) {
                baseImage = ImageIO.read(u);
            } else {
                File f = new File("receipt.png");
                if (f.exists()) {
                    baseImage = ImageIO.read(f);
                }
            }
        } catch (IOException ex) {
            System.err.println("Receipt background not found: " + ex.getMessage());
        }

        BufferedImage rendered = buildReceiptImage();
        if (rendered == null) {
            return;
        }

        Image scaled = rendered.getScaledInstance(439, 620, Image.SCALE_SMOOTH);
        receiptImageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        receiptImageLabel.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
        receiptImageLabel.setIcon(new ImageIcon(scaled));
    }

    private BufferedImage buildReceiptImage() {
        int W = (baseImage != null) ? baseImage.getWidth() : 709;
        int H = (baseImage != null) ? baseImage.getHeight() : 1002;

        BufferedImage canvas = new BufferedImage(W, H, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = canvas.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (baseImage != null) {
            g.drawImage(baseImage, 0, 0, W, H, null);
        } else {
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, W, H);
        }

        g.setColor(C_TEXT);

        g.setFont(new Font("Tahoma", Font.BOLD, 18));
        g.drawString("Order #" + (orderId > 0 ? orderId : "—"), 55, 232);

        g.setFont(new Font("Tahoma", Font.PLAIN, 13));
        g.drawString(new SimpleDateFormat("MMMM dd, yyyy  hh:mm a").format(new Date()),
                55, 252);

        divider(g, W, 264);

        g.setColor(C_TEXT);
        g.setFont(new Font("Tahoma", Font.BOLD, 15));
        g.drawString("Customer Information", 55, 284);

        int ly = 306;
        row(g, "Name", fname + " " + lname, 55, ly);
        row(g, "Phone", pnumber, 55, ly + 24);
        row(g, "Address", barangay + ", " + city + ",", 55, ly + 48);

        g.setFont(new Font("Tahoma", Font.PLAIN, 14));
        g.setColor(C_TEXT);
        g.drawString(province, 148, ly + 68);

        divider(g, W, ly + 82);

        g.setColor(C_TEXT);
        g.setFont(new Font("Tahoma", Font.BOLD, 15));
        g.drawString("Order Details", 55, ly + 102);

        int oy = ly + 124;
        row(g, "Product", pname, 55, oy);
        row(g, "Qty", String.valueOf(quantity), 55, oy + 24);
        row(g, "Price", "\u20b1" + String.format("%,.2f", (double) price), 55, oy + 48);
        row(g, "Payment", payment, 55, oy + 72);

        divider(g, W, oy + 88);

        boolean approved = "Approved".equalsIgnoreCase(status);
        Color badgeBg = approved ? new Color(34, 139, 34) : new Color(180, 40, 40);
        int bx = 55, by = oy + 100, bw = 160, bh = 30;
        g.setColor(badgeBg);
        g.fillRoundRect(bx, by, bw, bh, 10, 10);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Tahoma", Font.BOLD, 14));
        FontMetrics fm = g.getFontMetrics();
        g.drawString(status,
                bx + (bw - fm.stringWidth(status)) / 2,
                by + (bh + fm.getAscent()) / 2 - 3);

        g.setColor(C_TEXT);
        String totalStr = "\u20b1" + String.format("%,.2f", (double) total);
        g.setFont(new Font("Tahoma", Font.BOLD, 22));
        fm = g.getFontMetrics();
        g.drawString(totalStr, W - 65 - fm.stringWidth(totalStr), 636);

        g.dispose();
        return canvas;
    }

    private void row(Graphics2D g, String label, String value, int x, int y) {
        String lbl = label + " :  ";
        g.setFont(new Font("Tahoma", Font.BOLD, 14));
        g.setColor(C_TEXT);
        g.drawString(lbl, x, y);
        int w = g.getFontMetrics().stringWidth(lbl);
        g.setFont(new Font("Tahoma", Font.PLAIN, 14));
        g.drawString(value, x + w, y);
    }

    private void divider(Graphics2D g, int W, int y) {
        g.setColor(C_DIVIDER);
        g.fillRect(50, y, W - 100, 1);
        g.setColor(C_TEXT);
    }

    private void downloadPdf() {
        BufferedImage rendered = buildReceiptImage();
        if (rendered == null) {
            JOptionPane.showMessageDialog(this,
                    "Could not render receipt image.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Save Receipt as PDF");
        String defaultName = "Receipt_Order_"
                + (orderId > 0 ? orderId : "New")
                + "_" + new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        fc.setSelectedFile(new File(defaultName + ".pdf"));
        fc.setFileFilter(new FileNameExtensionFilter("PDF Files (*.pdf)", "pdf"));

        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File out = fc.getSelectedFile();
        if (!out.getName().toLowerCase().endsWith(".pdf")) {
            out = new File(out.getAbsolutePath() + ".pdf");
        }

        try {
            ByteArrayOutputStream jpegBuf = new ByteArrayOutputStream();
            ImageIO.write(rendered, "JPEG", jpegBuf);
            byte[] jpegBytes = jpegBuf.toByteArray();

            writePdf(out.getAbsolutePath(), jpegBytes,
                    rendered.getWidth(), rendered.getHeight());

            JOptionPane.showMessageDialog(this,
                    "PDF saved!\n" + out.getAbsolutePath(),
                    "Export Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Failed to save PDF:\n" + ex.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void writePdf(String filePath, byte[] jpegData, int imgW, int imgH)
            throws IOException {

        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();

        ps(buf, "%PDF-1.4\n");

        offsets.add(buf.size());
        ps(buf, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(buf.size());
        ps(buf, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(buf.size());
        ps(buf, "3 0 obj\n"
                + "<< /Type /Page /Parent 2 0 R\n"
                + "   /MediaBox [0 0 " + imgW + " " + imgH + "]\n"
                + "   /Contents 4 0 R\n"
                + "   /Resources << /XObject << /Img 5 0 R >> >>\n"
                + ">>\nendobj\n");

        String cs = "q\n" + imgW + " 0 0 " + imgH + " 0 0 cm\n/Img Do\nQ\n";
        byte[] csBytes = cs.getBytes("ISO-8859-1");
        offsets.add(buf.size());
        ps(buf, "4 0 obj\n<< /Length " + csBytes.length + " >>\nstream\n");
        buf.write(csBytes);
        ps(buf, "\nendstream\nendobj\n");

        offsets.add(buf.size());
        ps(buf, "5 0 obj\n"
                + "<< /Type /XObject /Subtype /Image\n"
                + "   /Width " + imgW + " /Height " + imgH + "\n"
                + "   /ColorSpace /DeviceRGB /BitsPerComponent 8\n"
                + "   /Filter /DCTDecode /Length " + jpegData.length + "\n"
                + ">>\nstream\n");
        buf.write(jpegData);
        ps(buf, "\nendstream\nendobj\n");

        int xrefOffset = buf.size();
        ps(buf, "xref\n0 " + (offsets.size() + 1) + "\n");
        ps(buf, "0000000000 65535 f \n");
        for (int off : offsets) {
            ps(buf, String.format("%010d 00000 n \n", off));
        }

        ps(buf, "trailer\n<< /Size " + (offsets.size() + 1) + " /Root 1 0 R >>\n"
                + "startxref\n" + xrefOffset + "\n%%EOF\n");

        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            buf.writeTo(fos);
        }
    }

    private void ps(ByteArrayOutputStream out, String s) throws IOException {
        out.write(s.getBytes("ISO-8859-1"));
    }

    private void writeStr(ByteArrayOutputStream out, String s) throws IOException {
        out.write(s.getBytes("ISO-8859-1"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        receiptImageLabel = new javax.swing.JLabel();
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
        jPanel1.add(receiptImageLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 120, 810, 600));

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
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new receipt().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel aboutpanel2;
    private javax.swing.JLabel account2;
    private javax.swing.JLabel caption2;
    private javax.swing.JLabel customerlabel;
    private javax.swing.JPanel customerpanel;
    private javax.swing.JLabel dashlabel;
    private javax.swing.JPanel dashpanel;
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
    private javax.swing.JPanel logout;
    private javax.swing.JPanel navpanel;
    private javax.swing.JPanel navpanel3;
    private javax.swing.JLabel orderlabel;
    private javax.swing.JPanel orderpanel;
    private javax.swing.JLabel prodlabel;
    private javax.swing.JLabel receiptImageLabel;
    private javax.swing.JLabel reportlabel;
    private javax.swing.JPanel reportpanel;
    private javax.swing.JPanel salespanel;
    private javax.swing.JLabel shop2;
    private javax.swing.JPanel shoppanel2;
    private javax.swing.JLabel userlabel;
    private javax.swing.JPanel userpanel;
    private javax.swing.JLabel usn12;
    // End of variables declaration//GEN-END:variables
}
