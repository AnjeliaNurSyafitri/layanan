package Koneksi;

import java.sql.*;//memanggil plugin sql
import javax.swing.*;//memanggil mysql jdbc
 
public class Koneksi {
    public static Connection KoneksiDB() {
        try {
            Class.forName("com.mysql.jdbc.Driver");// memanggil driver JDBC
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/layanan", "root", "");
            return conn;  
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    }
    
}
