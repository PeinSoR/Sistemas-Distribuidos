import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class Ejercicio3 {
    private static final long SEED = 12345L;
    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.out.println("Uso: java BenchmarkOrdenamiento <nCURPsPorLista> <mListas> <poolSize>");
            return;
        }
        int n = Integer.parseInt(args[0]);
        int m = Integer.parseInt(args[1]);
        int poolSize = Integer.parseInt(args[2]);
        if (n <= 0 || m <= 0 || poolSize <= 0) return;
        ArrayList<ArrayList<String>> listas = generarListas(m, n, SEED);
        ordenarConThreadPool(listas, poolSize);
    }

    static ArrayList<ArrayList<String>> generarListas(int m, int n, long seed) {
        Random rnd = new Random(seed);
        ArrayList<ArrayList<String>> listas = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            ArrayList<String> lista = new ArrayList<>(n);
            for (int j = 0; j < n; j++) {
                lista.add(generarCURP(rnd));
            }
            listas.add(lista);
        }
        return listas;
    }

    static void ordenarConThreadPool(ArrayList<ArrayList<String>> listas, int poolSize) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(poolSize);
        ArrayList<Future<?>> futures = new ArrayList<>(listas.size());
        for (ArrayList<String> lista : listas) {
            futures.add(pool.submit(() -> {
                lista.sort(BenchmarkOrdenamiento::comparePrefijo4);
            }));
        }
        for (Future<?> f : futures) f.get();
        pool.shutdown();
    }

    static int comparePrefijo4(String a, String b) {
        for (int i = 0; i < 4; i++) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);
            if (ca != cb) return ca - cb;
        }
        return 0;
    }

    static String generarCURP(Random rnd) {
        final char[] LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        final char[] NUMS = "0123456789".toCharArray();
        final char[] SEXO = "HM".toCharArray();
        final String[] ENTIDAD = {
                "AS","BC","BS","CC","CS","CH","CL","CM","DF","DG",
                "GT","GR","HG","JC","MC","MN","MS","NT","NL","OC",
                "PL","QT","QR","SP","SL","SR","TC","TL","TS","VZ",
                "YN","ZS"
        };
        StringBuilder sb = new StringBuilder(18);
        for (int i = 0; i < 4; i++) sb.append(LETRAS[rnd.nextInt(LETRAS.length)]);
        for (int i = 0; i < 6; i++) sb.append(NUMS[rnd.nextInt(NUMS.length)]);
        sb.append(SEXO[rnd.nextInt(SEXO.length)]);
        sb.append(ENTIDAD[rnd.nextInt(ENTIDAD.length)]);
        for (int i = 0; i < 3; i++) sb.append(LETRAS[rnd.nextInt(LETRAS.length)]);
        for (int i = 0; i < 2; i++) sb.append(NUMS[rnd.nextInt(NUMS.length)]);
        return sb.toString();
    }
}