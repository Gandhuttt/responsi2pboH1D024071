public class EWalletPayment implements PaymentMethod {

    // TODO: Buat atribut yang diperlukan, misalnya:
    // - nama penyedia layanan (contoh: Dana, OVO, Gopay)
    // - jumlah saldo
    // - nominal transaksi
    private String penyediaLayanan;
    private double saldo;
    private double nominalTransaksi;

    // TODO: Buat constructor untuk mengisi nilai atribut
    public EWalletPayment(String penyediaLayanan, double saldo, double nominalTransaksi) {
        this.penyediaLayanan = penyediaLayanan;
        this.saldo = saldo;
        this.nominalTransaksi = nominalTransaksi;
    }

    // TODO: Implementasikan semua method yang ada pada interface PaymentMethod
    @Override
    public void processPayment() {
        double totalBiaya = nominalTransaksi + getTransactionFee();
        if (saldo >= totalBiaya) {
            saldo -= totalBiaya;
            System.out.println("Pembayaran " + penyediaLayanan + " sebesar Rp" + nominalTransaksi + " berhasil diproses.");
            System.out.println("Biaya transaksi: Rp" + getTransactionFee());
        } else {
            System.out.println("Saldo tidak mencukupi. Transaksi gagal.");
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Metode: " + penyediaLayanan + " | Nominal: Rp" + nominalTransaksi + " | Biaya: Rp" + getTransactionFee();
    }

    @Override
    public double getTransactionFee() {
        return nominalTransaksi * 0.015;
    }

    @Override
    public double getBalance() {
        return saldo;
    }

    // Catatan:
    // - Pada method processPayment(), lakukan pengecekan kecukupan saldo
    // - Jika saldo cukup, kurangi saldo lalu tampilkan pesan berhasil
    // - Jika saldo tidak cukup, tampilkan pesan gagal

}
