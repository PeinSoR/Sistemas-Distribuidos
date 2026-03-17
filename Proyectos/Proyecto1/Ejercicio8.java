import java.util.Scanner;

public class Ejercicio8{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese un numero: ");
		int n1 = sc.nextInt();
		System.out.println("Ingrese otro numero: ");
		int n2 = sc.nextInt();

		if(n1 % n2 == 0){
			System.out.println(n1 + " es multiplo de " + n2);
		} else if (n2 % n1 == 0){
			System.out.println(n2 + " es multiplo de " + n1);
		} else {
			System.out.println(n1 + " y " + n2 + " no son multiplos entre si");
		}
	}
}
