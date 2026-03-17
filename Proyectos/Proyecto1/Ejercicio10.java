import java.util.Scanner;

public class Ejercicio10{
        public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
                System.out.println("Introduce un numero entero: ");
                int n = sc.nextInt();

                long factorial = 1;

                for (int i = 1; i <= n; i++){
                        factorial *= i;
                }
                System.out.println("El factorial de " + n + " es: " + factorial);
        }
}