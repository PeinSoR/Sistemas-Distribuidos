import java.util.concurrent.ThreadLocalRandom;

public class tokens {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);

        char[] cadenota = new char[n * 4];
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        for (int p = 0; p < n; p++) {
            int base = p * 4;
            cadenota[base]     = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 1] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 2] = (char) ('A' + rnd.nextInt(26));
            cadenota[base + 3] = ' ';
        }

        int ocurrencias = 0;
        int[] posiciones = new int[cadenota.length];

        for (int i = 0; i <= cadenota.length - 3; i++) {
            if (cadenota[i] == 'I' && cadenota[i + 1] == 'P' && cadenota[i + 2] == 'N') {
                posiciones[ocurrencias] = i;
                ocurrencias++;
            }
        }
        System.out.println("El numero de veces que se encontró 'IPN' es: " + ocurrencias);

        if (ocurrencias > 0) {
            System.out.print("Posiciones (indice en la cadenota): ");
            for (int k = 0; k < ocurrencias; k++) {
                System.out.print(posiciones[k]);
                if (k < ocurrencias - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
}