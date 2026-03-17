import java.util.Random;

public class Ejercicio2 implements Runnable {

    static char[] pila = new char[10];
    static int tope = -1;
    static Random random = new Random();

    int id;

    public Ejercicio2(int id) {
        this.id = id;
    }

    public static synchronized void modificar(int id) {

        if (id == 1) { // PRODUCTOR
            if (tope < 9) {
                char elemento = (char) (random.nextInt(26) + 'A');
                tope++;
                pila[tope] = elemento;
            }
        }

        if (id == 2) { // CONSUMIDOR
            if (tope >= 0) {
                pila[tope] = '\0';
                tope--;
            }
        }

        if (id == 3) { // MONITOR
            limpiarPantalla();
            imprimirPila();
        }
    }

    public static void imprimirPila() {
        System.out.println("Contenido de la pila:");
        for (int i = 0; i < pila.length; i++) {
            if (i <= tope)
                System.out.print("[" + pila[i] + "]");
            else
                System.out.print("[ ]");
        }
        System.out.println("\nTope: " + tope);
    }

    public static void limpiarPantalla() {
        try {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        while (true) {

            try {
                Thread.sleep(random.nextInt(1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            modificar(id);
        }
    }

    public static void main(String[] args) {

        Thread productor = new Thread(new Ejercicio2(1));
        Thread consumidor = new Thread(new Ejercicio2(2));
        Thread monitor = new Thread(new Ejercicio2(3));

        productor.start();
        consumidor.start();
        monitor.start();
    }
}