public class ValidatorNilai {
    private final float MIN_NILAI = 0;
    private final float MAX_NILAI = 100;

    public boolean validasiRentang(float nilai) {
        return nilai >= MIN_NILAI && nilai <= MAX_NILAI;
    }

    public boolean validasiSemua(float tugas, float uts, float uas) {
        return validasiRentang(tugas) &&
               validasiRentang(uts) &&
               validasiRentang(uas);
    }
}
