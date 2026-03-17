import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Ejercicio24{
    public static void main(String[] args) {
        File archivo = new File("numeros.txt");
        try (Scanner lector = new Scanner(archivo)) {
            int max = Integer.MIN_VALUE;
            int lineaMax = 0;
            int contadorLinea = 0;
            while (lector.hasNextInt()) {
                int num = lector.nextInt();
                contadorLinea++;
                if (num > max) {
                    max = num;
                    lineaMax = contadorLinea;
                }
            }
            if (contadorLinea > 0) {
                System.out.println("El número mayor es " + max + " en la línea " + lineaMax);
            } else {
                System.out.println("El archivo está vacío.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No encontré el archivo 'numeros.txt'. Créalo primero.");
        }
    }
}