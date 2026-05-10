import java.time.LocalDate;
public class DataNilai {
    private String idNilai;
    private float nilaiTugas;
    private float nilaiUTS;
    private float nilaiUAS;
    private float nilaiAkhir;
    private LocalDate tglInput;
    public DataNilai(String idNilai, float tugas, float uts, float uas) {
        this.idNilai = idNilai;
        this.nilaiTugas = tugas;
        this.nilaiUTS = uts;
        this.nilaiUAS = uas;
        this.tglInput = LocalDate.now();
        hitungNilaiAkhir();
    }
    public String getIdNilai() { return idNilai; }
    public float getNilaiTugas() { return nilaiTugas; }
    public float getNilaiUTS() { return nilaiUTS; }
    public float getNilaiUAS() { return nilaiUAS; }
    public float getNilaiAkhir() { return nilaiAkhir; }
    public void setNilaiTugas(float nilaiTugas) {
    if (nilaiTugas >= 0 && nilaiTugas <= 100) {
        this.nilaiTugas = nilaiTugas;
    } else {
        System.out.println("Error: Nilai tugas harus 0 - 100!");
    }
}
public void setNilaiUTS(float nilaiUTS) {
    if (nilaiUTS >= 0 && nilaiUTS <= 100) {
        this.nilaiUTS = nilaiUTS;
    } else {
        System.out.println("Error: Nilai UTS harus 0 - 100!");
    }
}
public void setNilaiUAS(float nilaiUAS) {
    if (nilaiUAS >= 0 && nilaiUAS <= 100) {
        this.nilaiUAS = nilaiUAS;
    } else {
        System.out.println("Error: Nilai UAS harus 0 - 100!");
    }
}
    public void hitungNilaiAkhir() {
        this.nilaiAkhir = (0.3f * nilaiTugas) + (0.3f * nilaiUTS) + (0.4f * nilaiUAS);
    }
    public void tampilkanInfo() {
        System.out.println("Nilai Akhir: " + nilaiAkhir);
    }
}
