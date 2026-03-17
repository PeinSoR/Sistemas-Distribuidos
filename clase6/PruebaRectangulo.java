public class PruebaRectangulo {

    public static double calcularArea(Rectangulo r) {
        double base = r.inferiorDerecha().abcisa() - r.superiorIzquierda().abcisa();
        double altura = r.superiorIzquierda().ordenada() - r.inferiorDerecha().ordenada();
        return base * altura;
    }
    public static void main(String[] args) {
        try {
            Coordenada si = new Coordenada(2, 3);
            Coordenada id = new Coordenada(5, 1);

            Rectangulo rect1 = new Rectangulo(si, id);

            System.out.println("Rectángulo:");
            System.out.println(rect1);
            System.out.println("Área: " + calcularArea(rect1));
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error al crear el objeto Rectangulo: " + e.getMessage());
        }
    }
}
