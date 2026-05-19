package lk.orm.project01.dto;

public class RegisterDTO {

    private String username;
    private String password;
    private String role;
    private String email;

    // ---- Constructors ----

    public RegisterDTO() {}

    public RegisterDTO(String username, String password, String role, String email) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
    }

    // ---- Getters & Setters ----

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "RegisterDTO{username='" + username + "', role='" + role + "'}";
    }
}
