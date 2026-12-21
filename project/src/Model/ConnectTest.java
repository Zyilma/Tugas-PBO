package src.Model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/katalog_bacaan";
        String user = "root";
        String password = "";

        String sql = "SELECT * FROM bacaan ORDER BY id";

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String judul = rs.getString("judul");
                String kategori = rs.getString("kategori");
                String status = rs.getString("status");
                double rating = rs.getDouble("rating");
                int progres = rs.getInt("progres");
                System.out.println(id + " | " + judul + " | " + kategori + " | "
                        + status + " | " + rating + " | " + progres + "%");
            }
        } catch (Exception e) {
            System.out.println("Gagal cek tabel: " + e.getMessage());
        }
    }
}