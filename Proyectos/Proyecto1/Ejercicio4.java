import java.util.Scanner;

public class Ejercicio4{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Para ax^2 + bx + c = 0");
		System.out.println("Ingrese el valor de (ax^2): ");
		double a = sc.nextDouble();
		System.out.println("Ingrese el valor de (bx): ");
		double b = sc.nextDouble();
		System.out.println("Ingrese el valor de (c): ");
		double c = sc.nextDouble();

		double discriminante = ( Math.pow(b,2) - (4 * a * c) );
		if(discriminante > 0){
			System.out.println("Hay dos soluciones reales: ");
			double x1 = (-b + Math.sqrt(discriminante)) / (2*a);
			double x2 = (-b - Math.sqrt(discriminante)) / (2*a);
			System.out.println("x1: " + x1);
			System.out.println("x2: " + x2);		
		} else if(discriminante == 0 ){
			System.out.println("Hay solo una solucion real: ");
			double x = (-b - Math.sqrt(discriminante)) / (2*a);
			System.out.println("x: " + x);
		} else {		
			System.out.println("No existen soluciones reales ");
		}
	}
}
