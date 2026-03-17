import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Ejercicio2 {

    public static void main(String[] args) throws Exception {

        // Se esperan 2 parámetros: n (CURPs por lista) y m (cantidad de listas)
        if (args.length != 2) {
            System.out.println("Uso: java ThreadPoolOrdenarArreglo <nCURPsPorLista> <mListas>");
            return;
        }

        int n = Integer.parseInt(args[0]); // CURPs por lista
        int m = Integer.parseInt(args[1]); // cantidad de listas

        if (n <= 0 || m <= 0) {
            System.out.println("n y m deben ser mayores a 0.");
            return;
        }

        // Crear m listas con n CURPs cada una
        ArrayList<ArrayList<String>> listas = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<String> lista = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                lista.add(getCURP());
            }
            listas.add(lista);
        }

        // Imprimir listas sin ordenar
        System.out.println("Contenido de todas las listas:");
        for (int i = 0; i < listas.size(); i++) {
            System.out.println("Lista " + (i + 1) + ": " + listas.get(i));
        }
        System.out.println();

        // Thread Pool de 2 hilos
        ExecutorService pool = Executors.newFixedThreadPool(2);

        // Guardamos los futures solo para esperar a que terminen
        ArrayList<Future<?>> futures = new ArrayList<>();

        // Enviar m tareas (una tarea = ordenar una lista)
        for (int i = 0; i < listas.size(); i++) {
            final int idx = i;

            Future<?> f = pool.submit(() -> {
                ArrayList<String> ordenada = ordenarPorPrefijo(listas.get(idx));

                // Para que no se mezclen impresiones entre hilos
                synchronized (System.out) {
                    System.out.println("Ordenando arraylist en hilo: " + Thread.currentThread().getName());
                    System.out.println(ordenada);
                }
            });

            futures.add(f);
        }

        // Esperar a que todas las tareas terminen
        for (Future<?> f : futures) {
            f.get();
        }

        pool.shutdown();
    }

    // Ordena por el prefijo (primeras 4 letras) usando inserción ordenada en lista temporal
    static ArrayList<String> ordenarPorPrefijo(ArrayList<String> lista) {
        ArrayList<String> temporal = new ArrayList<>();
        for (String curp : lista) {
            insertarOrdenadoPorPrefijo(temporal, curp);
        }
        return temporal;
    }

    static void insertarOrdenadoPorPrefijo(ArrayList<String> lista, String nuevaCURP) {
        String prefijoNueva = nuevaCURP.substring(0, 4);

        for (int i = 0; i < lista.size(); i++) {
            String prefijoActual = lista.get(i).substring(0, 4);

            if (prefijoNueva.compareTo(prefijoActual) < 0) {
                lista.add(i, nuevaCURP);
                return;
            }
        }

        lista.add(nuevaCURP);
    }

    // Genera una CURP aleatoria (misma lógica que traías)
    static String getCURP() {
        String Letra = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Numero = "0123456789";
        String Sexo = "HM";
        String[] Entidad = {
                "AS", "BC", "BS", "CC", "CS", "CH", "CL", "CM", "DF", "DG",
                "GT", "GR", "HG", "JC", "MC", "MN", "MS", "NT", "NL", "OC",
                "PL", "QT", "QR", "SP", "SL", "SR", "TC", "TL", "TS", "VZ",
                "YN", "ZS"
        };

        int indice;
        StringBuilder sb = new StringBuilder(18);

        for (int i = 0; i < 4; i++) { // 4 letras
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }

        for (int i = 0; i < 6; i++) { // 6 números
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }

        indice = (int) (Sexo.length() * Math.random()); // 1 sexo
        sb.append(Sexo.charAt(indice));

        sb.append(Entidad[(int) (Math.random() * Entidad.length)]); // 2 entidad

        for (int i = 0; i < 3; i++) { // 3 letras
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }

        for (int i = 0; i < 2; i++) { // 2 números
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }

        return sb.toString();
    }
}
