import java.util.Scanner;

public class MainNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("---SISTEM DATA NILAI MAHASISWA---");
        Mahasiswa m = new Mahasiswa( "A20", "dhea", "abcdefgh", "dhea@mail.com", Role.MAHASISWA, "42530022", "Dhea", "Teknologi Informasi", 2022 );
        Dosen d = new Dosen( "U02", "budi", "abcdef", "budi@mail.com", Role.DOSEN, "D01", "Budi");
        MataKuliah mk = new MataKuliah("MK01", "Pemrograman Java", 3);

        System.out.print("Nilai Tugas: ");
        float tugas = input.nextFloat();
        System.out.print("Nilai UTS: ");
        float uts = input.nextFloat();
        System.out.print("Nilai UAS: ");
        float uas = input.nextFloat();

        ValidatorNilai validator = new ValidatorNilai();
        DataNilai nilaiValid = null;
        if (validator.validasiSemua(tugas, uts, uas)) {
            nilaiValid = new DataNilai("N01", tugas, uts, uas); 
            m.tampilkanInfo();
            d.tampilkanInfo();
            mk.tampilkanInfo();
            nilaiValid.tampilkanInfo();
        } else {
            System.out.println("Error: Nilai tidak valid!");
        }

        if (nilaiValid != null) {
            LaporanNilai laporan = new LaporanNilai("L01");
            laporan.cetakLaporan(m);
            laporan.tampilkanRingkasan(m, mk, nilaiValid);
        }
        input.close();
    }
}