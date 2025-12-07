
class BarangMusik {

    // Deklarasikan variabel/state yang diperlukan di sini
    private String kodeUnik;
    private String nama;
    private double hargaSatuan;
    private int jumlahStok;

    // Constructor
    public BarangMusik(String kodeUnik, String nama) {
        this.kodeUnik = kodeUnik;
        this.nama = nama;
        hargaSatuan = 0;
        jumlahStok = 0;
    }

    public BarangMusik(String kodeUnik, String nama, double hargaSatuan) {
        this.kodeUnik = kodeUnik;
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        jumlahStok = 0;
    }

    public BarangMusik(String kodeUnik, String nama, double hargaSatuan, int jumlahStok) {
        this.kodeUnik = kodeUnik;
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        this.jumlahStok = jumlahStok;
    }

    void ubahHarga(double hargaBaru) {
        this.hargaSatuan = hargaBaru;
    }

    void tambahStok(int jumlah) {
        jumlahStok = jumlahStok + jumlah;
    }

    void tampilInfo() {
        System.out.println("Alat Musik " + nama
                + " | Kode: " + kodeUnik
                + " | Harga; Rp" + hargaSatuan
                + " | Stok: " + jumlahStok + " unit");
    }
}
