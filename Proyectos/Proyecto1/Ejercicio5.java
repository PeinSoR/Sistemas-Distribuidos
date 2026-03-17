import java.util.Scanner;
public class Ejercicio5{
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese una calficiacion del 0-100");
		int calificacion = sc.nextInt();
		if(100 >= calificacion && calificacion >= 90){
			System.out.println("A - ¡Muy bien!");
		} else if (89 >= calificacion && calificacion >= 80){
			System.out.println("B - Bien");
		} else if (79>= calificacion && calificacion >= 60){
			System.out.println("C - suficiente");
		} else if (59>= calificacion && calificacion>= 0){
			System.out.println("F - No suficiente");
		}
	}
}
