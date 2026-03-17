import java.io.FileReader;
import java.io.IOException;
import java.util.*;
public class Ejercicio2 {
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
        List<Map.Entry<Character, Integer>> lista =
                new ArrayList<>(mapaCaracteres.entrySet());

        Collections.sort(lista, new Comparator<Map.Entry<Character, Integer>>() {
            @Override
            public int compare(Map.Entry<Character, Integer> e1,
                               Map.Entry<Character, Integer> e2) {
                return e1.getValue().compareTo(e2.getValue());
            }
        });
        System.out.println("Caracteres ordenados de menor a mayor ocurrencia:\n");

        for (Map.Entry<Character, Integer> entry : lista) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue());
        }
    }
}