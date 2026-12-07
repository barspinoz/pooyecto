package menus;

import java.util.Scanner;
import java.io.*;

import usuarios.*;

public class MenuCliente {

    private String nicknameAdmin = "elAdministrador", contrasenaAdmin = "3l4dm1n";

    public int entrarMenu(Scanner entrada) {

        Administrador administrador = new Administrador(nicknameAdmin, contrasenaAdmin);
        
        // ATRIBUTOS
        String lectura = null;

        // LEER ARCHIVOS
        String archivoContrasenas = "pwd.txt";
        String archivoUsuarios = "usr.txt";
        
        String pwd = null, usr = null;

        // LEER CONTRASEÑA
        try (BufferedReader lector = new BufferedReader(new FileReader(archivoContrasenas))) {
            pwd = lector.readLine();
        } catch (Exception e) {
            System.err.println("Error al leer los usuarios: " + e.getMessage());
        }

        // LEER USUARIO
        try (BufferedReader lector = new BufferedReader(new FileReader(archivoUsuarios))) {
            usr = lector.readLine();
        } catch (Exception e) {
            System.err.println("Error al leer los usuarios: " + e.getMessage());
        }

        do {

            System.out.print("Ingrese su usuario: ");
            lectura = entrada.nextLine();

            if (lectura.equals(usr)) { // USUARIO CLIENTE
                System.out.print("Ingrese su contraseña: ");
                lectura = entrada.nextLine();
                if (lectura.equals(pwd)) {
                    entrarMenuCliente(entrada);
                    break;
                }
            } else if(lectura.equals(administrador.getAdminNickname())) { // USUARIO ADMINISTRADOR
                System.out.print("Ingrese su contraseña: ");
                lectura = entrada.nextLine();
                if (lectura.equals(administrador.getAdminContrasena())) {
                    System.out.println("PROXIMAMENTE");
                    break;
                }
            }else {
                System.err.println("Usuario/Contraseña incorrecta, vuelva a intentar");
                return 0;
            }
            
        } while (lectura != null);

        return 1;
    }

    public void entrarMenuCliente(Scanner entrada) {
        int opcion = 0;
        
        do {
            System.out.println("== MENÚ CLIENTE ==");
            System.out.println("1. No disponible");
            System.out.println("2. No disponible");
            System.out.println("3. Salir");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("No disponible");
                    break;
                case 2:
                    System.out.println("No disponible");
                    break;
                case 3:
                    System.out.println("Adiós");
                    break;
            
                default:
                    break;
            }
            
        } while (opcion == 1 || opcion == 2);

    }
}
