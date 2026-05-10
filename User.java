public class User {
    private String idUser;
    private String username;
    private String password;
    private String email;
    private Role role;
    public User(String idUser, String username, String password, String email, Role role) {
        this.idUser = idUser;
        this.username = username;
        setPassword(password); 
        setEmail(email);
        this.role = role;
    }
    public String getIdUser() { return idUser; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public void setUsername(String username) {
        if (username != null && !username.isEmpty()) {
            this.username = username;
        } else {
            System.out.println("Error: Username tidak boleh kosong!");
        }
    }
    public void setPassword(String password) {
        if (password != null && password.length() >= 6) {
            this.password = password;
        } else {
            System.out.println("Error: Password minimal 6 karakter!");
        }
    }
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Error: Format email tidak valid!");
        }
    }
    public void setRole(Role role) {
        if (role != null) {
            this.role = role;
        } else {
            System.out.println("Error: Role tidak boleh null!");
        }
    }
    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    public boolean login(String username, String password) {
        return this.username.equals(username) && checkPassword(password);
    }
    public void logout() {
        System.out.println("User logout...");
    }
}