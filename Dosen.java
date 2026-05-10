public class Dosen extends User {
    private String idDosen;
    private String nama;
    public Dosen(String idUser, String username, String password, String email, Role role,
                 String idDosen, String nama) {
        super(idUser, username, password, email, role);
        this.idDosen = idDosen;
        setNama(nama);
    }
    public String getIdDosen() { return idDosen; }
    public String getNama() { return nama; }
    public void setIdDosen(String idDosen) {
        if (idDosen != null && !idDosen.isEmpty()) {
            this.idDosen = idDosen;
        } else {
            System.out.println("Error: ID Dosen tidak boleh kosong!");
        }
    }
    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        } else {
            System.out.println("Error: Nama dosen tidak boleh kosong!");
        }
    }
    public void tampilkanInfo() {
        System.out.println(
            "Dosen: " + idDosen + " - " + nama +
            " | Email: " + getEmail() +
            " | Username: " + getUsername()
        );
    }
}