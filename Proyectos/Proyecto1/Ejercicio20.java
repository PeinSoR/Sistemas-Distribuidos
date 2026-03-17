import java.util.Random;
public class Ejercicio20{
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random rand = new Random();
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        System.out.print("Generados: ");
        for(int i=0; i<10; i++) {
            arr[i] = rand.nextInt(100);
            System.out.print(arr[i] + " ");
            if(arr[i] > mayor) mayor = arr[i];
            if(arr[i] < menor) menor = arr[i];
        }
        System.out.println();
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }
}