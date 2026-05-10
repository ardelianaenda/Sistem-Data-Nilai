import java.time.LocalDate;

public class LaporanNilai {
    private String idLaporan;
    private LocalDate tanggalCetak;

    public LaporanNilai(String idLaporan) {
        this.idLaporan = idLaporan;
        this.tanggalCetak = LocalDate.now();
    }

    public String getIdLaporan() { return idLaporan; }

    public void cetakLaporan(Mahasiswa m) {
        System.out.println("\nLaporan Nilai Keseluruhan: ");
    }

    public void tampilkanRingkasan(Mahasiswa m, MataKuliah mk, DataNilai dn) {
    System.out.println("Nama       : " + m.getNama());
    System.out.println("NIM        : " + m.getNim());
    System.out.println("Mata Kuliah: " + mk.getNamaMk());
    System.out.println("Tugas      : " + dn.getNilaiTugas());
    System.out.println("UTS        : " + dn.getNilaiUTS());
    System.out.println("UAS        : " + dn.getNilaiUAS());
    System.out.println("Nilai Akhir: " + dn.getNilaiAkhir());
}
}