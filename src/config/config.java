package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import net.proteanit.sql.DbUtils;

public class config {

    public static Connection connectDB() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC"); // Load the SQLite JDBC driver
            con = DriverManager.getConnection("jdbc:sqlite:register.db"); // Establish connection
            System.out.println("Connection Successful");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }

    public void addRecord(String sql, Object... values) {
        try (Connection conn = connectDB();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            pstmt.executeUpdate();
            System.out.println("Record added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding record: " + e.getMessage());
        }
    }

    public String authenticate(String sql, Object... values) {
        try (Connection conn = connectDB();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("type");
                }
            }
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }

    public void displayData(String sql, javax.swing.JTable table) {
        try (Connection conn = connectDB();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            // This line automatically maps the Resultset to your JTable
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException e) {
            System.out.println("Error displaying data: " + e.getMessage());
        }
    }

    public ResultSet getData(String sql) throws SQLException {
        Connection conn = connectDB();
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(sql);
    }

    public javax.swing.table.TableModel getTableData(String sql) {
        try (Connection conn = connectDB();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            return net.proteanit.sql.DbUtils.resultSetToTableModel(rs);

        } catch (SQLException e) {
            System.out.println("Error fetching data: " + e.getMessage());
            return new javax.swing.table.DefaultTableModel();
        }
    }

    public void deleteData(int id, String table) {
        try (Connection conn = connectDB();
                PreparedStatement pst = conn.prepareStatement("DELETE FROM " + table + " WHERE id=?")) {

            pst.setInt(1, id);
            int rowsDeleted = pst.executeUpdate();

            if (rowsDeleted > 0) {
                javax.swing.JOptionPane.showMessageDialog(null, "Deleted Successfully");
            } else {
                System.out.println("Deletion Failed");
            }

        } catch (SQLException ex) {
            System.out.println("Connection Error:" + ex);
        }

    }
}
