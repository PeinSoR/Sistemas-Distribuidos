import java.util.Scanner;
public class Ejercicio3{
public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese la cantidad de segundos: ");
		int segundos = sc.nextInt();
		int horas = segundos / 3600;
		int restoSegundos = segundos % 3600;
		
		int minutos = restoSegundos / 60;
		int segundosRestantes = restoSegundos % 60;

		System.out.println(segundos + " segundos equivalen a: \n " + horas + " horas, \n" + minutos + " minutos, \n" + segundosRestantes + " segundos");	
	}
}
