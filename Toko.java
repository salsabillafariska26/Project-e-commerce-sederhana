public class Toko {
    private Produk[] daftarProduk;
    private int[] keranjangIndex;   // untuk menyimpan nomor urut produk di keranjang
    private int[] keranjangJumlah;  // untuk menyimpan jumlah beli tiap produk
    private int jumlahItem;         // banyak jenis barang di keranjang

    public Toko() {
        daftarProduk = new Produk[6];
        daftarProduk[0] = new Produk("Kaos Polos", 50000, 10);
        daftarProduk[1] = new Produk("Celana Jeans", 150000, 5);
        daftarProduk[2] = new Produk("Sepatu Sneakers", 300000, 4);
        daftarProduk[3] = new Produk("Tas Ransel", 200000, 6);
        daftarProduk[4] = new Produk("Topi", 35000, 15);
        daftarProduk[5] = new Produk("Jam Tangan", 500000, 3);

        keranjangIndex = new int[10];
        keranjangJumlah = new int[10];
        jumlahItem = 0;
    }

    public boolean isKeranjangKosong() {
        return jumlahItem == 0;
    }

    // Menampilkan semua produk
    public void tampilkanProduk() {
        System.out.println("\n--- DAFTAR PRODUK ---");
        for (int i = 0; i < daftarProduk.length; i++) {
            Produk p = daftarProduk[i];
            System.out.println((i + 1) + ". " + p.getNama() + " | Rp " + p.getHarga()
                    + " | Stok: " + p.getStok());
        }
    }

    // Menambah barang ke keranjang
    public void tambahKeranjang(int nomor, int jumlah) {
        if (nomor < 1 || nomor > daftarProduk.length) {
            System.out.println("Nomor produk tidak valid.");
            return;
        }
        if (jumlah <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            return;
        }

        Produk p = daftarProduk[nomor - 1];

        // cek apakah produk sudah ada di keranjang
        int posisi = -1;
        for (int j = 0; j < jumlahItem; j++) {
            if (keranjangIndex[j] == nomor - 1) {
                posisi = j;
            }
        }

        int sudahAda = 0;
        if (posisi != -1) {
            sudahAda = keranjangJumlah[posisi];
        }

        if (sudahAda + jumlah > p.getStok()) {
            System.out.println("Stok tidak cukup. Stok " + p.getNama()
                    + " tinggal " + p.getStok());
            return;
        }

        if (posisi != -1) {
            keranjangJumlah[posisi] = keranjangJumlah[posisi] + jumlah;
        } else {
            if (jumlahItem == keranjangIndex.length) {
                System.out.println("Keranjang penuh.");
                return;
            }
            keranjangIndex[jumlahItem] = nomor - 1;
            keranjangJumlah[jumlahItem] = jumlah;
            jumlahItem++;
        }
        System.out.println(jumlah + " " + p.getNama() + " ditambahkan ke keranjang.");
    }

    // Menghitung total harga isi keranjang
    public int hitungTotal() {
        int total = 0;
        for (int i = 0; i < jumlahItem; i++) {
            total = total + daftarProduk[keranjangIndex[i]].getHarga() * keranjangJumlah[i];
        }
        return total;
    }

    // Menampilkan isi keranjang
    public void lihatKeranjang() {
        System.out.println("\n--- KERANJANG ---");
        if (jumlahItem == 0) {
            System.out.println("Keranjang masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahItem; i++) {
            Produk p = daftarProduk[keranjangIndex[i]];
            int subtotal = p.getHarga() * keranjangJumlah[i];
            System.out.println((i + 1) + ". " + p.getNama() + " x" + keranjangJumlah[i]
                    + " = Rp " + subtotal);
        }
        System.out.println("Total belanja: Rp " + hitungTotal());
    }

    // Checkout: hitung diskon, ongkir, biaya COD, lalu cetak struk
    // metode: 1 = Transfer, 2 = COD (biaya Rp 5000)
    public void checkout(String namaPembeli, int metode) {
        if (jumlahItem == 0) {
            System.out.println("Keranjang kosong, tidak bisa checkout.");
            return;
        }

        int total = hitungTotal();

        int diskon = 0;
        if (total >= 500000) {
            diskon = total * 10 / 100;
        } else if (total >= 200000) {
            diskon = total * 5 / 100;
        }

        int ongkir = 0;
        if (total < 150000) {
            ongkir = 10000;
        }

        int biayaCod = 0;
        String namaMetode = "Transfer";
        if (metode == 2) {
            biayaCod = 5000;
            namaMetode = "COD";
        }

        int bayar = total - diskon + ongkir + biayaCod;

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Pembeli     : " + namaPembeli);
        for (int i = 0; i < jumlahItem; i++) {
            Produk p = daftarProduk[keranjangIndex[i]];
            System.out.println(p.getNama() + " x" + keranjangJumlah[i]
                    + " = Rp " + (p.getHarga() * keranjangJumlah[i]));
        }
        System.out.println("Total belanja : Rp " + total);
        System.out.println("Diskon        : Rp " + diskon);
        System.out.println("Ongkir        : Rp " + ongkir);
        System.out.println("Biaya COD     : Rp " + biayaCod);
        System.out.println("Pembayaran    : " + namaMetode);
        System.out.println("TOTAL BAYAR   : Rp " + bayar);
        System.out.println("===========================");

        // kurangi stok dan kosongkan keranjang
        for (int i = 0; i < jumlahItem; i++) {
            daftarProduk[keranjangIndex[i]].kurangiStok(keranjangJumlah[i]);
        }
        jumlahItem = 0;
        System.out.println("Terima kasih sudah berbelanja!");
    }
}
