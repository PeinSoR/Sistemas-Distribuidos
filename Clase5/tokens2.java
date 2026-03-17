import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
public class tokens2 {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        boolean imprimirPosiciones = (args.length > 1 && args[1].equalsIgnoreCase("pos"));
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        StringBuilder cadenota = new StringBuilder(n * 4);
        for (int p = 0; p < n; p++) {
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append((char) ('A' + rnd.nextInt(26)));
            cadenota.append(' ');
        }
        int ocurrencias = 0;
        int fromIndex = 0;
        int[] posiciones = imprimirPosiciones ? new int[16] : null;
        while (true) {
            int idx = cadenota.indexOf("IPN", fromIndex);
            if (idx == -1) break;
            if (imprimirPosiciones) {
                if (ocurrencias == posiciones.length) {
                    posiciones = Arrays.copyOf(posiciones, posiciones.length * 2);
                }
                posiciones[ocurrencias] = idx; 
            }
            ocurrencias++;
            fromIndex = idx + 3; 
        }
        System.out.println("El numero de veces que se encontró 'IPN' es: " + ocurrencias);
        if (imprimirPosiciones && ocurrencias > 0) {
            System.out.print("Posiciones: ");
            for (int i = 0; i < ocurrencias; i++) {
                System.out.print(posiciones[i]);
                if (i < ocurrencias - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
}
