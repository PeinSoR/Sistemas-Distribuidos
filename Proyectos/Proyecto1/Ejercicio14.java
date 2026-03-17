import java.util.Scanner;
public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce número inicial: ");
        int num = sc.nextInt();
        while (num <= 150) {
            System.out.print(num + (num + 5 <= 150 ? ", " : ""));
            num += 5;
        }
        System.out.println();
    }
}