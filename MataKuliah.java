public class MataKuliah {
    private String kodeMk;
    private String namaMk;
    private int sks;

    public MataKuliah(String kodeMk, String namaMk, int sks) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
    }

    public String getKodeMk() { return kodeMk; }
    public String getNamaMk() { return namaMk; }
    public int getSks() { return sks; }

    public void setNamaMk(String namaMk) {
        if (!namaMk.isEmpty()) {
            this.namaMk = namaMk;
        }
    }
    public void setSks(int sks) {
        if (sks > 0) {
            this.sks = sks;
        }
    }
    public void tampilkanInfo() {
        System.out.println(kodeMk + " - " + namaMk);
    }
}
