/**
 *
 * @author Daniel Eduardo Chuchuca Tacuri
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        do {
            System.out.print("Ingrese un número positivo: ");
            numero = sc.nextInt();

            if (numero >= 0) {
                cantidad++;
                suma += numero;
            }

        } while (numero >= 0);

        System.out.println("Cantidad: " + cantidad);
        System.out.println("Suma: " + suma);
    }
}