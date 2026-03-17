import java.util.Scanner;

public class Ejercicio7{
public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Bienvenido al portal de CFE");
		System.out.println("Ingrese su tipo de contrato:");
		System.out.println("(1) Hogar");
		System.out.println("(2) Negocio");
		int op = sc.nextInt();
		System.out.println("Ingrese la cantidad de kW consumidos");
		int kw = sc.nextInt();
		switch(op){
            case 1:
                double total = 0;
                if (kw > 2100) {
                    total += 250 * 0.65;
                    total += 250 * 0.85;
                    total += 700 * 1.50;
                    total += 900 * 2.50;
                    total += (kw - 2100) * 3.00;
                } else if (kw > 1200) {
                    total += 250 * 0.65;
                    total += 250 * 0.85;
                    total += 700 * 1.50;
                    total += (kw - 1200) * 2.50;
                } else if (kw > 500) {
                    total += 250 * 0.65;
                    total += 250 * 0.85;
                    total += (kw - 500) * 1.50;
                } else if (kw > 250) {
                    total += 250 * 0.65;
                    total += (kw - 250) * 0.85;
                } else {
                    total += kw * 0.65;
                }
                System.out.println("Total a pagar: $" + total);
                break;

            case 2:
                double totalNegocio = kw * 5.0;
                System.out.println("Total a pagar: $" + totalNegocio);
                break;
			default:
                System.out.println("Opcion no valida");
		}
	}
}
