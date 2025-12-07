
class Manajer extends Karyawan {

    private double tunjangan;

    public Manajer(String nama, double gaji, double tunjangan) {
        super(nama, gaji);
        this.tunjangan = tunjangan;
    }

    @Override
    void tampilInfo() {
        System.out.println("Status: Manajer");
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + gaji + " | Tunjangan: Rp" + tunjangan);
        System.out.println("Total Pendapatan: Rp" + (gaji + tunjangan));
    }
}
