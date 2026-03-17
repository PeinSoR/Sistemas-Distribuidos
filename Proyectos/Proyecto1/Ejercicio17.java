import java.util.Scanner;
public class Ejercicio17{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Dato " + (i+1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        System.out.println("Datos ingresados:");
        for (int x : numeros) {
            System.out.print(x + " ");
        }
    }
}