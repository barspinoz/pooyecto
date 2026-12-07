import java.util.Scanner;

import menus.MenuPrincipal;

public class Main {

    public static void main(String[] args) {
        // ENTRADA
        Scanner entrada = new Scanner(System.in);

        // OBJETOS MENÚ
        MenuPrincipal mp = new MenuPrincipal();

        // LLAMADA A LOS MENÚS
        mp.menuPrincipal(entrada);

        entrada.close();
    }
    
}
