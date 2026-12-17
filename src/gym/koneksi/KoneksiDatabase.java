package gym.koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDatabase {

    private static final String URL = System.getProperty("gym.db.url", "jdbc:mariadb://localhost:3306/db_gym");
    private static final String USER = System.getProperty("gym.db.user", "root");
    private static final String PASSWORD = System.getProperty("gym.db.pass", "");

    public static Connection getKoneksi() {
        Connection conn = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver MariaDB tidak ditemukan!\n" + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi database gagal!\n" + e.getMessage());
        }
        return conn;
    }
}
