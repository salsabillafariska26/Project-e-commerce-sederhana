public class Produk {
    // Data produk dibuat private (enkapsulasi)
    private String nama;
    private int harga;
    private int stok;

    public Produk(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Kurangi stok setelah barang dibeli
    public void kurangiStok(int jumlah) {
        stok = stok - jumlah;
    }
}
