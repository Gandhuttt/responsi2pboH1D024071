
class UjiKaryawan {

    public static void main(String[] args) {
        System.out.println("=== DATA KARYAWAN TECHMAJU ===");

        Karyawan budi = new Karyawan("Budi Santoso", 4000000);
        budi.tampilInfo();

        System.out.println();

        Manajer siti = new Manajer("Siti Aminah", 6000000, 2500000);
        siti.tampilInfo();
    }
}
