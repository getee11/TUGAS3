package databse;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PesananControler {
    private Connection conn;

    public PesananControler(Connection conn) {
        this.conn = conn;
    }

    // ✅ Tambah pesanan baru
    public void tambahPesanan(int idPelanggan, String namaProduk, int jumlah, double totalHarga) {
        String sql = "INSERT INTO pesanan (id_pelanggan, nama_produk, jumlah, total_harga) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPelanggan);
            stmt.setString(2, namaProduk);
            stmt.setInt(3, jumlah);
            stmt.setDouble(4, totalHarga);
            stmt.executeUpdate();
            System.out.println("✅ Pesanan berhasil ditambahkan!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal menambah pesanan: " + e.getMessage());
        }
    }

    // ✅ Lihat semua pesanan
    public List<String> getSemuaPesanan() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT p.id_pesanan, pl.nama, p.nama_produk, p.jumlah, p.total_harga " +
                "FROM pesanan p " +
                "JOIN pelanggan pl ON p.id_pelanggan = pl.id";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String data = String.format("ID: %d | Pelanggan: %s | Produk: %s | Jumlah: %d | Total: %.2f",
                        rs.getInt("id_pesanan"), rs.getString("nama"), rs.getString("nama_produk"),
                        rs.getInt("jumlah"), rs.getDouble("total_harga"));
                list.add(data);
            }
        } catch (SQLException e) {
            System.out.println("❌ Gagal mengambil data pesanan: " + e.getMessage());
        }
        return list;
    }

    // ✅ Update pesanan
    public void updatePesanan(int id, int idPelanggan, String namaProduk, int jumlah, double totalHarga) {
    	String sql = "UPDATE pesanan SET id_pelanggan = ?, nama_produk = ?, jumlah = ?, total_harga = ? WHERE id_pesanan = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPelanggan);
            stmt.setString(2, namaProduk);
            stmt.setInt(3, jumlah);
            stmt.setDouble(4, totalHarga);
            stmt.setInt(5, id);
            stmt.executeUpdate();
            System.out.println("✅ Pesanan berhasil diperbarui!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal update pesanan: " + e.getMessage());
        }
    }

    // ✅ Hapus pesanan
    public void hapusPesanan(int id) {
        String sql = "DELETE FROM pesanan WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Pesanan berhasil dihapus!");
        } catch (SQLException e) {
            System.out.println("❌ Gagal hapus pesanan: " + e.getMessage());
        }
    }
}
