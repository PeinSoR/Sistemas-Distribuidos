import java.util.Scanner;
public class Ejercicio16{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        double sumaCuadrados = 0;
        System.out.println("Introduce números (0 para terminar):");
        numero = scanner.nextInt();
        while (numero != 0) {
            sumaCuadrados += Math.pow(numero, 2);
            numero = scanner.nextInt();
        }
        System.out.println("La suma de los cuadrados es: " + sumaCuadrados);
    }
}