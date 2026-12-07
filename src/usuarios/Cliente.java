package usuarios;

import java.util.Scanner;

public class Cliente extends Persona{

    public Cliente(String nickname, String nombre, String ap, String am, String contrasena) {
        super(nickname, nombre, ap, am, contrasena);
    }

    public String crearCliente (Scanner entrada) {

        // ATRIBUTOS
        String opcion = "n";
        
        // NUEVO OBJETO DE TIPO CLIENTE
        Cliente cliente = new Cliente(getNickname(), getNombre(), getAp(), getAm(), getContrasena());

        do {
            System.out.print("Nickname: ");
            String nickname = entrada.nextLine();
            cliente.setNickname(nickname);

            System.out.print("Nombre: ");
            String nombre = entrada.nextLine();
            cliente.setNickname(nombre);

            System.out.print("Apellido paterno: ");
            String ap = entrada.nextLine();
            cliente.setNickname(ap);

            System.out.print("Apellido materno: ");
            String am = entrada.nextLine();
            cliente.setNickname(am);

            System.out.print("Contraseña: ");
            String contrasena = entrada.nextLine();
            cliente.setNickname(contrasena);

            System.out.println("¿Los datos son correctos? (s/n)");
            opcion = entrada.nextLine();
            
        } while (opcion.equalsIgnoreCase("n"));

        return cliente.getNickname();

    }
    
}
