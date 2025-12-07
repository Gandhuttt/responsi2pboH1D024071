public class UjiSDM {
    public static void main(String[] args) {
        
        // ==========================================================
        // DATA UJI COBA
        // ==========================================================
        
        // 1. BUAT OBJEK ProgrammerMagang
        // Gunakan constructor dengan data: "Andi", 50000.0, "1234".
        ProgrammerMagang magang = new ProgrammerMagang("Andi", 50000.0, "1234");
        
        
        // 2. PENGUJIAN METODE BERURUTAN
        
        // Panggil method hitungGaji(160).
        magang.hitungGaji(160);
        
        // Cetak hasil dari method getStatusCuti().
        System.out.println("Status cuti: " + magang.getStatusCuti());
        
        // Panggil login("9999") (Tes PIN salah).
        magang.login("9999");
        
        // Panggil login("1234") (Tes PIN benar).
        magang.login("1234");
        
        // Cetak hasil dari method getRoleAkses().
        System.out.println("Role akses: " + magang.getRoleAkses());
        
        // Panggil perpanjangKontrak(6).
        magang.perpanjangKontrak(6);
        
        // Panggil logout().
        magang.logout();
    }
}
