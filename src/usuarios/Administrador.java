package usuarios;

public class Administrador {

    private String nickname, contrasena;

    // MÉTODO CONSTRUCTOR
    public Administrador(String nickname, String contrasena) {
        this.nickname = nickname;
        this.contrasena = contrasena;
    }

    public String getAdminNickname() {
        return nickname;
    }

    public void setAdminNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAdminContrasena() {
        return contrasena;
    }

    public void setAdminContrasena(String contrasena) {
        this.contrasena = contrasena; 
    }
}
