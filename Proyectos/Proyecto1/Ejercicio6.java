import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el valor de la compra: ");
        double compra = sc.nextDouble();

        System.out.print("\nIngrese su nombre: ");
        sc.nextLine();
        String nombre = sc.nextLine().trim();

        System.out.print("\nIngrese su edad: ");
        int edad = sc.nextInt();

        System.out.print("\nSexo (M/F): ");
        String sexo = sc.next();

        boolean mujer = sexo.equalsIgnoreCase("F") ||
                sexo.equalsIgnoreCase("Mujer") ||
                sexo.equalsIgnoreCase("Femenino");
        boolean edadRango = edad >= 16 && edad <= 22;

        String nombreMin = nombre.toLowerCase().trim();
        boolean nombreValido = nombreMin.equals("teresa") ||
                nombreMin.equals("tere") ||
                nombreMin.equals("teresita");

        if((mujer && edadRango) || nombreValido) {
            double descuento = compra * 0.07;
            compra -= descuento;
            System.out.println("Descuento del 7% aplicado!");
        } else {
            System.out.println("No aplicas para el descuento de Hamburguesas Teresita");
        }

        System.out.println("Total a pagar: $" + compra);
    }
}