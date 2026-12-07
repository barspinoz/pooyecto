package menus;

import java.util.Scanner;

import utilidades.*;

public class MenuPrincipal {

    public void menuPrincipal(Scanner entrada) {

        // DECLARACIÓN DE OBJETOS A UTILIZAR
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        MenuCliente menuCliente = new MenuCliente();

        // ATRIBUTOS
        int opcion;

        do {

            System.out.println("== MENÚ PRINCIPAL ==");
            System.out.println("1. Nuevo registro de cliente");
            System.out.println("2. Ingreso al sistema");
            System.out.println("3. Salir del programa");

            opcion = entrada.nextInt();
            
            switch (opcion) {
                case 1:
                    entrada.nextLine();
                    gestorUsuarios.crearUsuario(entrada); // REGISTRO DE CLIENTE
                    break;

                case 2:
                    entrada.nextLine();
                    menuCliente.entrarMenu(entrada); // INGRESO AL SISTEMA
                    break;

                case 3:
                    System.out.println("Adiós");
                    break;
            
                default:
                    // MANEJO DE EXCEPCIÓN
                    System.out.println("Opcion no válida");
                    break;
            }

        } while(opcion == 1 || opcion == 2);

    }

}
