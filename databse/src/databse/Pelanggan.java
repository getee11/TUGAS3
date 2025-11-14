package databse;

public class Pelanggan {
    private int id;
    private String nama;
    private String email;
    private String jenisMember;

    public Pelanggan() {}

    public Pelanggan(int id, String nama, String email, String jenisMember) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.jenisMember = jenisMember;
    }

    // ✅ Setter dan Getter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getJenisMember() {
        return jenisMember;
    }

    public void setJenisMember(String jenisMember) {
        this.jenisMember = jenisMember;
    }

    
    public String toString() {
        return "Pelanggan {" +
                "id=" + id +
                ", nama='" + nama + '\'' +
                ", email='" + email + '\'' +
                ", jenisMember='" + jenisMember + '\'' +
                '}';
    }
}
