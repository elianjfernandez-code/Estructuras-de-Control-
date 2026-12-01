/**
 * @author [Complete aquí su nombre completo]
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US); // los decimales se escriben con punto
        double numero, mayor, menor;
        System.out.print("Ingrese el número 1 de 10: ");
        numero = entrada.nextDouble();
        mayor = numero; // el primer número es, por ahora, el mayor y el menor
        menor = numero;
        for (int i = 2; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + " de 10: ");
            numero = entrada.nextDouble();
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }
        System.out.println();
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        entrada.close();
    }
}
