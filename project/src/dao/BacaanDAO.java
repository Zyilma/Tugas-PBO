package src.dao;

import src.Model.Bacaan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class BacaanDAO {

    public static ArrayList<Bacaan> ambilSemua() throws SQLException {
        ArrayList<Bacaan> hasil = new ArrayList<>();
        String sql = "SELECT id, judul, kategori, status, rating, progres FROM bacaan ORDER BY id";
        try (Connection c = DBUtil.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                hasil.add(new Bacaan(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getString("kategori"),
                        rs.getString("status"),
                        rs.getDouble("rating"),
                        rs.getInt("progres")));
            }
        }
        return hasil;
    }

    public static void tambah(Bacaan b) throws SQLException {
        String sql = "INSERT INTO bacaan (judul, kategori, status, rating, progres) VALUES (?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getJudul());
            ps.setString(2, b.getKategori());
            ps.setString(3, b.getStatus());
            ps.setDouble(4, b.getRating());
            ps.setInt(5, b.getProgres());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) {
                    b.setId(k.getInt(1));
                }
            }
        }
    }

    public static void ubah(int id, String status, double rating, int progres) throws SQLException {
        String sql = "UPDATE bacaan SET status = ?, rating = ?, progres = ? WHERE id = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setDouble(2, rating);
            ps.setInt(3, progres);
            ps.setInt(4, id);
            ps.executeUpdate();
        }
    }

    public static void hapus(int id) throws SQLException {
        String sql = "DELETE FROM bacaan WHERE id = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
