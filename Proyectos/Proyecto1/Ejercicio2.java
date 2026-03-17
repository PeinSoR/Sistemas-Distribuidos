import java.util.Scanner;

public class Ejercicio2{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingresa el valor del lado (a): ");
		float a = sc.nextFloat();
		System.out.println("Ingresa el valor del lado (b): ");
		float b = sc.nextFloat();
		System.out.println("Ingresa el valor de la altura (h): ");
		float h = sc.nextFloat();
		float area = (((a+b)/2)*h);
		System.out.printf("El area es: %.2f%n", area);
	}
}
