import java.util.Scanner;

public class Ejercicio9{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingresa un numero (1-3000): ");
		int num = sc.nextInt();
		if (num < 1 || num > 3000){
			System.out.println("Fuera de rango");
			return;
		}
		int[] valores = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
		String[] simbolos = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
		StringBuilder romano = new StringBuilder();
		for(int i = 0; i < valores.length; i++){
			while(num >= valores[i]){
				num -= valores[i];
				romano.append(simbolos[i]);
			}
		}
		System.out.println("En romano: " + romano.toString());
	}
}
