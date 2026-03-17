import java.util.Scanner;
public class Ejercicio13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cadena: ");
        String texto = sc.nextLine();
        String invertida = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }
        System.out.println("Al reves: " + invertida);
    }
}