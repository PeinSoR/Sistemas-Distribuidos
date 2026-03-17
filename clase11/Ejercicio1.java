import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
public class Ejercicio1 {

    public static void main(String[] args) {
        String nombreArchivo = "El_viejo_y_el_mar.txt";
        Map<Character, Integer> mapaCaracteres = new HashMap<>();

        try (FileReader lector = new FileReader(nombreArchivo)) {
            int caracter;
            while ((caracter = lector.read()) != -1) {
                char c = (char) caracter;
                if (mapaCaracteres.containsKey(c)) {
                    mapaCaracteres.put(c, mapaCaracteres.get(c) + 1);
                } else {
                    mapaCaracteres.put(c, 1);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        System.out.println("Número de caracteres distintos: " + mapaCaracteres.size());
        System.out.println("\nCaracteres y sus ocurrencias:");
        for (Map.Entry<Character, Integer> entry : mapaCaracteres.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }
}