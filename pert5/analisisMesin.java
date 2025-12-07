class analisisMesin {
    public static void main(String[] args) {

        // Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] daftarMesin = new defaultMesin[5];

        // Isi array dengan objek mesinMotor
        daftarMesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");

        // Isi array dengan objek mesinTraktor
        daftarMesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);

        // Isi array dengan objek mesinTraktorListrik
        daftarMesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        daftarMesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        daftarMesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        for (defaultMesin mesin : daftarMesin) {
            mesin.tampilInfo();
            System.out.println("Kategori: " + mesin.kategoriMesin());
            System.out.println("Performa: " + mesin.nilaiPerforma());
            System.out.println();
        }

        // Loop untuk menampilkan kategori dan performa

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof)
        for (defaultMesin mesin : daftarMesin) {
            if (mesin instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) mesin).suaraMesin();
            } else if (mesin instanceof mesinTraktor) {
                ((mesinTraktor) mesin).suaraMesin();
            } else if (mesin instanceof mesinMotor) {
                ((mesinMotor) mesin).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi
        defaultMesin mesinTerbaik = daftarMesin[0];
        for (defaultMesin mesin : daftarMesin) {
            if (mesin.nilaiPerforma() > mesinTerbaik.nilaiPerforma()) {
                mesinTerbaik = mesin;
            }
        }
        System.out.println(mesinTerbaik.namaMesin + " -> " + mesinTerbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi
        defaultMesin[] salinan = daftarMesin.clone();
        for (int i = 0; i < salinan.length - 1; i++) {
            for (int j = i + 1; j < salinan.length; j++) {
                if (salinan[j].nilaiPerforma() > salinan[i].nilaiPerforma()) {
                    defaultMesin temp = salinan[i];
                    salinan[i] = salinan[j];
                    salinan[j] = temp;
                }
            }
        }

        for (int i = 0; i < 3 && i < salinan.length; i++) {
            System.out.println((i + 1) + ". " + salinan[i].namaMesin + " -> " + salinan[i].nilaiPerforma());
        }
    }
}
