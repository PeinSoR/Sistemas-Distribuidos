public class Ejercicio11{
    public static void main(String[] args) {
        System.out.println("Números que cumplen la condición:");
        for (int i = 1; i <= 5000; i++) {
            int numero = i;
            int sumaCubos = 0;
            int temp = numero;
            while (temp > 0) {
                int digito = temp % 10;
                sumaCubos += Math.pow(digito, 3);
                temp /= 10;
            }
            if (sumaCubos == numero) {
                System.out.println(numero);
            }
        }
    }
}