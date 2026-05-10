public class Mahasiswa extends User {
    private String nim;
    private String nama;
    private String jurusan;
    private int angkatan;
    public Mahasiswa(String idUser, String username, String password, String email, Role role,
                     String nim, String nama, String jurusan, int angkatan) {
        super(idUser, username, password, email, role);
        this.nim = nim;
        this.nama = nama;
        setJurusan(jurusan);     
        setAngkatan(angkatan);   
    }
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getJurusan() { return jurusan; }
    public int getAngkatan() { return angkatan; }
    public void setNim(String nim) {
        if (nim != null && nim.length() >= 5) {
            this.nim = nim;
        } else {
            System.out.println("Error: NIM tidak valid!");
        }
    }
    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("Error: Nama tidak boleh kosong!");
        }
    }
    public void setJurusan(String jurusan) {
        if (jurusan != null && !jurusan.isEmpty()) {
            this.jurusan = jurusan;
        } else {
            System.out.println("Error: Jurusan tidak boleh kosong!");
        }
    }
    public void setAngkatan(int angkatan) {
        if (angkatan >= 2000) {
            this.angkatan = angkatan;
        } else {
            System.out.println("Error: Angkatan harus di atas tahun 2000!");
        }
    }
    public void tampilkanInfo() {
        System.out.println(
            "Mahasiswa: " + nim + " - " + nama +
            " | Email: " + getEmail() +
            " | Username: " + getUsername()
        );
    }
}