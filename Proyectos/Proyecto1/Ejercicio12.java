public class Ejercicio12{
    public static void main(String[] args) {
        double saldo = 0;
        for (int anio = 1; anio <= 20; anio++) {
            if (anio <= 10) {
                saldo += 500;
            }
            saldo = saldo * 1.05;
            System.out.printf("Año %d: $%.2f%n", anio, saldo);
        }
        System.out.printf("Total final tras 20 años: $%.2f%n", saldo);
    }
}