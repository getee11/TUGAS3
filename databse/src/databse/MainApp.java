package databse;

import java.sql.Connection;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        Scanner scanner = new Scanner(System.in);

        PelangganController pelangganCtrl = new PelangganController(conn);
        PesananControler pesananCtrl = new PesananControler(conn);

        while (true) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Kelola Pelanggan");
            System.out.println("2. Kelola Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    menuPelanggan(pelangganCtrl, scanner);
                    break;
                case 2:
                    // ✅ Menu pesanan dipisah ke file lain
                    MenuPesanan.menuPesanan(pesananCtrl, scanner);
                    break;
                case 0:
                    System.out.println("Keluar dari program...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void menuPelanggan(PelangganController pelangganCtrl, Scanner scanner) {
        System.out.println("\n--- Tambah Pelanggan ---");
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telepon: ");
        String telepon = scanner.nextLine();

        pelangganCtrl.tambahPelanggan(nama, email, telepon);
    }
}
