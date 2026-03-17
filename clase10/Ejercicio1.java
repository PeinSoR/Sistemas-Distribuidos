public class Ejercicio1 implements Runnable {

    static int variable_compartida = 0;
    static int n;
    int id;

    public Ejercicio1(int id) {
        this.id = id;
    }

    public static synchronized void modifica(int id) {

        if (id == 1) {
            variable_compartida++;
            //System.out.println("Hilo 1: " + variable_compartida++);
        }
        if (id == 2) {
            variable_compartida--;
            //System.out.println("Hilo 2: " + variable_compartida--);
        }
    }

    @Override
    public void run() {
        for (int i = 0; i < n; i++) {
            modifica(id);

        }
    }

    public static void main(String[] args) throws InterruptedException {

        n = Integer.parseInt(args[0]);

        Thread hilo1 = new Thread(new Ejercicio1(1));
        Thread hilo2 = new Thread(new Ejercicio1(2));

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.out.println("Valor final: " + variable_compartida);
    }
}