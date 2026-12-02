/**
 * @author Elian Javier Fernandez Franco 
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US); 

        double numero;
        double suma = 0;
        int cantidad = 0;

        System.out.print("Ingrese un número positivo (negativo para terminar): ");
        numero = entrada.nextDouble();

        while (numero >= 0) {
            cantidad++;
            suma = suma + numero;
            System.out.print("Ingrese un número positivo (negativo para terminar): ");
            numero = entrada.nextDouble();
        }

        System.out.println();
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);

        entrada.close();
    }
}
