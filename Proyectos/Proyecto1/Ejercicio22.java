import java.util.Scanner;
public class Ejercicio22{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] A = new int[3][3];
        int[][] B = new int[3][3];
        int[][] C = new int[3][3];
        System.out.println("Matriz A:");
        llenarMatriz(A, scanner);
        System.out.println("Matriz B:");
        llenarMatriz(B, scanner);
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        System.out.println("Resultado AxB:");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.print(C[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void llenarMatriz(int[][] m, Scanner s){
        for(int i=0; i<m.length; i++)
            for(int j=0; j<m[0].length; j++)
                m[i][j] = s.nextInt();
    }
}