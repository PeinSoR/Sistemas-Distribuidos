public class Main {

    public static void main(String[] args) {

        // Crear figuras
        TrianguloEq triangulo = new TrianguloEq(new Coordenada(0, 0), 6);
        Rectangulo rectangulo = new Rectangulo(new Coordenada(4, 4), 8, 4);

        // Mostrar datos iniciales
        System.out.println("=== POSICIÓN INICIAL ===");

        System.out.println("\nTriángulo equilátero:");
        System.out.println("Área: " + triangulo.area());
        for (Coordenada v : triangulo.getVertices()) {
            System.out.println(v);
        }

        System.out.println("\nRectángulo:");
        System.out.println("Área: " + rectangulo.area());
        for (Coordenada v : rectangulo.getVertices()) {
            System.out.println(v);
        }

        // Desplazar figuras
        triangulo.desplazar(3, 2);
        rectangulo.desplazar(-2, 1);

        // Mostrar datos después del desplazamiento
        System.out.println("\n=== DESPUÉS DE DESPLAZAR ===");

        System.out.println("\nTriángulo equilátero:");
        System.out.println("Área: " + triangulo.area());
        for (Coordenada v : triangulo.getVertices()) {
            System.out.println(v);
        }

        System.out.println("\nRectángulo:");
        System.out.println("Área: " + rectangulo.area());
        for (Coordenada v : rectangulo.getVertices()) {
            System.out.println(v);
        }
    }
}
