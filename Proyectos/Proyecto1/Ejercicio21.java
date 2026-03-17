import java.util.Scanner;
public class Ejercicio21{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        System.out.println("Llena la matriz 5x5:");
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                matriz[i][j] = scanner.nextInt();
            }
        }
        int suma = 0;
        for(int i=0; i<5; i++){
            suma += matriz[i][i];
        }
        System.out.println("Suma diagonal principal: " + suma);
    }
}