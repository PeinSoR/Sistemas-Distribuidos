import java.util.Scanner;
public class Ejercicio18{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] x = new int[10];
        int[] y = new int[10];
        int[] z = new int[20];
        System.out.println("Llenar arreglo X:");
        for(int i=0; i<10; i++) x[i] = scanner.nextInt();
        System.out.println("Llenar arreglo Y:");
        for(int i=0; i<10; i++) y[i] = scanner.nextInt();
        int k = 0;
        for(int i=0; i<10; i++) {
            z[k] = x[i];
            k++;
            z[k] = y[i];
            k++;
        }
        System.out.println("Arreglo mezclado:");
        for(int val : z) System.out.print(val + " ");
    }
}