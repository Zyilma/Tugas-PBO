package src.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DBUtil {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String NAMA_DB = "katalog_bacaan";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    private static final String OPSI = "?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String URL_SERVER = "jdbc:mysql://" + HOST + ":" + PORT + "/" + OPSI;
    private static final String URL_DB = "jdbc:mysql://" + HOST + ":" + PORT + "/" + NAMA_DB + OPSI;

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL_DB, USER, PASSWORD);
    }

    public static void siapkan() throws SQLException {
        try (Connection c = DriverManager.getConnection(URL_SERVER, USER, PASSWORD);
             Statement st = c.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + NAMA_DB);
        }

        try (Connection c = getConnection(); Statement st = c.createStatement()) {
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS bacaan ("
              + " id INT AUTO_INCREMENT PRIMARY KEY,"
              + " judul VARCHAR(150) NOT NULL,"
              + " kategori ENUM('Buku','Komik','Film') NOT NULL,"
              + " status ENUM('Sedang Dibaca','Selesai','Wishlist') NOT NULL,"
              + " rating DECIMAL(2,1) NOT NULL DEFAULT 0.0,"
              + " progres TINYINT UNSIGNED NOT NULL DEFAULT 0,"
              + " CONSTRAINT chk_rating CHECK (rating BETWEEN 0 AND 5),"
              + " CONSTRAINT chk_progres CHECK (progres BETWEEN 0 AND 100)"
              + ")");

            try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM bacaan")) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    st.executeUpdate(
                        "INSERT INTO bacaan (judul, kategori, status, rating, progres) VALUES"
                      + " ('Laskar Pelangi','Buku','Selesai',4.8,100),"
                      + " ('Atomic Habits','Buku','Sedang Dibaca',4.7,60),"
                      + " ('One Piece Vol. 100','Komik','Sedang Dibaca',4.9,40),"
                      + " ('Your Name','Film','Selesai',4.6,100),"
                      + " ('Dilan 1990','Buku','Wishlist',4.2,0),"
                      + " ('Demon Slayer Vol. 1','Komik','Wishlist',4.5,0)");
                }
            }
        }
    }
}
