public class PaymentTest {

    public static void main(String[] args) {

        // TODO:
        // - Buat objek dari EWalletPayment
        // - Panggil method yang telah dibuat untuk menguji fungsionalitas
        // - Tampilkan hasil akhir informasi saldo dan detail pembayaran
        //
        // Contoh alur (boleh diikuti atau dimodifikasi oleh praktikan):
        // 1. Menampilkan data sebelum transaksi
        // 2. Memproses pembayaran
        // 3. Menampilkan data setelah transaksi
        EWalletPayment pembayaran = new EWalletPayment("Dana", 500000.0, 125000.0);

        System.out.println("=== UJI COBA PEMBAYARAN E-WALLET ===");
        System.out.println("Saldo awal: Rp" + pembayaran.getBalance());
        System.out.println("Detail transaksi: " + pembayaran.getPaymentDetails());

        System.out.println("\nMemproses transaksi...");
        pembayaran.processPayment();

        System.out.println("\nSaldo setelah transaksi: Rp" + pembayaran.getBalance());
        System.out.println("Detail transaksi: " + pembayaran.getPaymentDetails());

    }
}
