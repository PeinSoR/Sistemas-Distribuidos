import java.util.Scanner;

public class Ejercicio1{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingresa el valor de radio");
		float radio = sc.nextFloat();
		System.out.println("Ingresa el valor de la altura");
		float altura = sc.nextFloat();
		double cilindro = (Math.PI*(Math.pow(radio,2))*altura);
        	double cono = cilindro/3;
        	System.out.printf("El volumen del cilindro es: %.4f%n", cilindro);
        	System.out.printf("El volumen del cono es: %.4f%n", cono);
        	System.out.printf("La diferencia de volumen es: %.4f%n", (cilindro-cono));
	}
}
