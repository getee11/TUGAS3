package databse;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganController {
    private Connection conn;

    public PelangganController(Connection conn) {
        this.conn = conn;
    }

    // CREATE
    public void tambahPelanggan(String nama, String alamat, String noTelp) {
        try {
        	String sql = "INSERT INTO pelanggan (nama, email, telepon) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, alamat);
            ps.setString(3, noTelp);
            ps.executeUpdate();
            System.out.println("✅ Pelanggan berhasil ditambahkan!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal menambah pelanggan: " + e.getMessage());
        }
    }

    // READ
    public List<String> getSemuaPelanggan() {
        List<String> pelangganList = new ArrayList<>();
        try {
            String sql = "SELECT * FROM pelanggan";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                pelangganList.add(rs.getInt("id") + " - " + rs.getString("nama"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Gagal mengambil data pelanggan: " + e.getMessage());
        }
        return pelangganList;
    }

    // UPDATE
    public void updatePelanggan(int id, String nama, String alamat, String noTelp) {
        try {
            String sql = "UPDATE pelanggan SET nama=?, alamat=?, no_telp=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, alamat);
            ps.setString(3, noTelp);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("✅ Data pelanggan berhasil diupdate!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal update pelanggan: " + e.getMessage());
        }
    }

    // DELETE
    public void hapusPelanggan(int id) {
        try {
            String sql = "DELETE FROM pelanggan WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Pelanggan berhasil dihapus!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal menghapus pelanggan: " + e.getMessage());
        }
    }
}
