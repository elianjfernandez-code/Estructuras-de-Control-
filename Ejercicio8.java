/**
 * @author [Complete aquí su nombre completo]
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String contrasena;

        do {
            System.out.print("Ingrese la contraseña: ");
            contrasena = entrada.nextLine();

            if (!contrasena.equals("java2026")) {
                System.out.println("Contraseña incorrecta. Intente de nuevo.");
            }
        } while (!contrasena.equals("java2026"));

        System.out.println("Acceso concedido.");

        entrada.close();
    }
}
