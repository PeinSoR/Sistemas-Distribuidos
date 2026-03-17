import java.util.Scanner;
public class Ejercicio15{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = (int) (Math.random() * 100) + 1;
        int intento = -1;
        System.out.println("He pensado un numero del 1 al 100. \n Adivina que numero es...\n (pulsa 0 para salir)");
        while (intento != secreto) {
            System.out.print("Tu intento: ");
            intento = sc.nextInt();
            if (intento == 0) {
                System.out.println("Te rendiste. El número era " + secreto);
                break;
            }
            if (intento > secreto) {
                System.out.println("Menos...");
            } else if (intento < secreto) {
                System.out.println("Más...");
            } else {
                System.out.println("Adivinaste.");
            }
        }
    }
}