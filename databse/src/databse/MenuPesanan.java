package databse;

import java.util.List;
import java.util.Scanner;

public class MenuPesanan {
    public static void menuPesanan(PesananControler pesananCtrl, Scanner scanner) {
        while (true) {
            System.out.println("\n=== MENU PESANAN ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Lihat Semua Pesanan");
            System.out.println("3. Update Pesanan");
            System.out.println("4. Hapus Pesanan");
            System.out.println("0. Kembali");
            System.out.print("Pilih menu: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahPesanan(pesananCtrl, scanner);
                    break;
                case 2:
                    lihatPesanan(pesananCtrl);
                    break;
                case 3:
                    updatePesanan(pesananCtrl, scanner);
                    break;
                case 4:
                    hapusPesanan(pesananCtrl, scanner);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void tambahPesanan(PesananControler pesananCtrl, Scanner scanner) {
        System.out.println("\n--- Tambah Pesanan ---");
        System.out.print("ID Pelanggan: ");
        int idPelanggan = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nama Produk: ");
        String namaProduk = scanner.nextLine();
        System.out.print("Jumlah: ");
        int jumlah = scanner.nextInt();
        System.out.print("Total Harga: ");
        double totalHarga = scanner.nextDouble();
        scanner.nextLine();

        pesananCtrl.tambahPesanan(idPelanggan, namaProduk, jumlah, totalHarga);
    }

    private static void lihatPesanan(PesananControler pesananCtrl) {
        System.out.println("\n--- Daftar Pesanan ---");
        List<String> pesananList = pesananCtrl.getSemuaPesanan();
        for (String p : pesananList) {
            System.out.println(p);
        }
    }

    private static void updatePesanan(PesananControler pesananCtrl, Scanner scanner) {
        System.out.print("Masukkan ID Pesanan yang ingin diupdate: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("ID Pelanggan baru: ");
        int idPelanggan = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nama Produk baru: ");
        String namaProduk = scanner.nextLine();
        System.out.print("Jumlah baru: ");
        int jumlah = scanner.nextInt();
        System.out.print("Total Harga baru: ");
        double totalHarga = scanner.nextDouble();
        scanner.nextLine();

        pesananCtrl.updatePesanan(id, idPelanggan, namaProduk, jumlah, totalHarga);
    }

    private static void hapusPesanan(PesananControler pesananCtrl, Scanner scanner) {
        System.out.print("Masukkan ID Pesanan yang ingin dihapus: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        pesananCtrl.hapusPesanan(id);
    }
}
