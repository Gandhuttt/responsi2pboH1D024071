
class Customer {

    protected String namaLengkap;
    protected String nomorIdentitas;
    protected int total;

    public Customer(String namaLengkap, String nomorIdentitas, int total) {
        this.namaLengkap = namaLengkap;
        this.nomorIdentitas = nomorIdentitas;
        this.total = total;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + namaLengkap + " | ID: " + nomorIdentitas + " | Total Belanja: Rp" + total);
    }
}
