
class Member extends Customer {

    private int poin;
    private String level;

    public Member(String namaLengkap, String nomorIdentitas, int total, int poin, String level) {
        super(namaLengkap, nomorIdentitas, total);
        this.poin = poin;
        this.level = level;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Poin Reward: " + poin + " | Level: " + level);
    }
}
