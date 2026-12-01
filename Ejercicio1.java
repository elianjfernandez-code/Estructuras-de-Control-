/**
 * @author [Complete aquí su nombre completo]
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US); // los decimales se escriben con punto

        String nombre;
        int edad;
        String carrera;
        double estatura;

        System.out.print("Ingrese su nombre: ");
        nombre = entrada.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();
        entrada.nextLine(); // limpia el salto de línea que queda en el buffer
        System.out.print("Ingrese su carrera: ");
        carrera = entrada.nextLine();
        System.out.print("Ingrese su estatura en metros (use punto, ej. 1.65): ");
        estatura = entrada.nextDouble();

        System.out.println();
        System.out.println("===== DATOS INGRESADOS =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");

        entrada.close();
    }
}
