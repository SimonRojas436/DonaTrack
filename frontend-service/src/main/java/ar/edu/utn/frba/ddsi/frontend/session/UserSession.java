package ar.edu.utn.frba.ddsi.frontend.session;

public class UserSession {
    private static UserSession instance;
    private String email;
    private String role; // DONANTE, BENEFICIARIO, ADMIN
    private String nombre;
    private boolean authenticated;

    private UserSession() {
        this.authenticated = false;
    }

    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public void login(String email, String role, String nombre) {
        this.email = email;
        this.role = role;
        this.nombre = nombre;
        this.authenticated = true;
    }

    public void logout() {
        this.email = null;
        this.role = null;
        this.nombre = null;
        this.authenticated = false;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }

    public boolean isDonante() {
        return "DONANTE".equals(role);
    }

    public boolean isBeneficiario() {
        return "BENEFICIARIO".equals(role);
    }
}
