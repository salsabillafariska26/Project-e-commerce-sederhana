import java.util.Scanner;

public class TokoOnline {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
            Toko toko = new Toko();

            System.out.print("Masukkan nama Anda: ");
            String nama = input.next();
            System.out.println("Selamat datang, " + nama + "!");

            int menu = -1;
            while (menu != 0) {
                System.out.println("\n=== TOKO ONLINE ===");
                System.out.println("1. Lihat produk");
                System.out.println("2. Tambah ke keranjang");
                System.out.println("3. Lihat keranjang");
                System.out.println("4. Checkout");
                System.out.println("0. Keluar");
                System.out.print("Pilih menu: ");
                menu = input.nextInt();

                if (menu == 1) {
                    toko.tampilkanProduk();
                } else if (menu == 2) {
                    toko.tampilkanProduk();
                    System.out.print("Nomor produk: ");
                    int nomor = input.nextInt();
                    System.out.print("Jumlah: ");
                    int jumlah = input.nextInt();
                    toko.tambahKeranjang(nomor, jumlah);
                } else if (menu == 3) {
                    toko.lihatKeranjang();
                } else if (menu == 4) {
                    if (toko.isKeranjangKosong()) {
                        System.out.println("Keranjang kosong, belanja dulu ya.");
                    } else {
                        toko.lihatKeranjang();
                        int metode = 0;
                        while (metode != 1 && metode != 2) {
                            System.out.println("Metode pembayaran: 1. Transfer  2. COD (+Rp 5000)");
                            System.out.print("Pilih: ");
                            metode = input.nextInt();
                        }
                        toko.checkout(nama, metode);
                    }
                } else if (menu != 0) {
                    System.out.println("Menu tidak valid.");
                }
            }
            System.out.println("Sampai jumpa, " + nama + "!");
        }
    }

