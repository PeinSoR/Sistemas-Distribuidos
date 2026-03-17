import java.util.Scanner;
public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Introduce 10 números:");
        for(int i = 0; i < 10; i++) {
            arr[i] = scanner.nextInt();
        }
        for(int i = 0; i < 5; i++) {
            int temp = arr[i];
            arr[i] = arr[9 - i];
            arr[9 - i] = temp;
        }
        System.out.println("Arreglo invertido:");
        for(int n : arr) {
            System.out.print(n + " ");
        }
    }
}