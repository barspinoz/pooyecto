package usuarios;

import java.io.*;

public class Persona implements Serializable{
    private String nickname, nombre, ap, am, contrasena;

    // MÉTODO CONSTRUCTOR
    public Persona(String nickname, String nombre, String ap, String am, String contrasena) {
        this.nickname = nickname;
        this.nombre = nombre;
        this.ap = ap;
        this.am = am;
        this.contrasena = contrasena;
    }
 
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAp() {
        return ap;
    }

    public void setAp(String ap) {
        this.ap = ap;
    }

    public String getAm() {
        return am;
    }

    public void setAm(String am) {
        this.am = am;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
