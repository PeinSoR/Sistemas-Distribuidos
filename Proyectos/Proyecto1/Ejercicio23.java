import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;
public class Ejercicio23{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String ruta = "datos.txt";
        try (FileWriter fw = new FileWriter(ruta, true);
             PrintWriter pw = new PrintWriter(fw)) {
            int edad;
            do {
                System.out.print("Edad (0 para salir): ");
                edad = scanner.nextInt();
                if (edad == 0) break;
                System.out.print("Estatura: ");
                double estatura = scanner.nextDouble();
                pw.println(edad + ", " + estatura);
                System.out.println("Guardado.");
            } while (edad != 0);
        } catch (IOException e) {
            System.out.println("Error con el archivo: " + e.getMessage());
        }
    }
}