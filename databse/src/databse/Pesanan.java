package databse;

public class Pesanan {
    private int idPesanan;
    private int idPelanggan;     
    private String namaProduk;
    private int jumlah;
    private double totalHarga;

    public Pesanan() {}

    public Pesanan(int idPesanan, int idPelanggan, String namaProduk, int jumlah, double totalHarga) {
        this.idPesanan = idPesanan;
        this.idPelanggan = idPelanggan;
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String toString() {
        return "Pesanan {" +
                "idPesanan=" + idPesanan +
                ", idPelanggan=" + idPelanggan +
                ", namaProduk='" + namaProduk + '\'' +
                ", jumlah=" + jumlah +
                ", totalHarga=" + totalHarga +
                '}';
    }
}

