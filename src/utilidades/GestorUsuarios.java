package utilidades;

import java.io.*;
import java.util.Scanner;

import usuarios.Cliente;

public class GestorUsuarios {

    public void crearUsuario(Scanner entrada) {

        String archivoUsuarios = "usr.txt";
        String archivoContrasenas = "pwd.txt";

        String nickname = null, nombre = null, ap = null, am = null, contrasena = null;

        Cliente cliente = new Cliente(nickname, nombre, ap, am, contrasena);

        cliente.crearCliente(entrada);

        String usr = cliente.getNickname();
        String pwd = cliente.getContrasena();

        // GUARDAR USUARIO
        try (FileWriter escritor = new FileWriter(archivoUsuarios)) {
            escritor.write(usr);
            System.out.println("Usuario registrado con éxito.");
            
        } catch (Exception e) {
            System.err.println("Error al guardar el usuario: " + e.getMessage());
        }

        // GUARDAR CONTRASEÑA
        try (FileWriter escritor = new FileWriter(archivoContrasenas)) {
            escritor.write(pwd);
            System.out.println("Contraseña registrada con éxito.");
            
        } catch (Exception e) {
            System.err.println("Error al guardar la contraseña: " + e.getMessage());
        }
    }
    
}
