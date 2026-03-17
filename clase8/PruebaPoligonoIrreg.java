public class PruebaPoligonoIrreg {
    public static void main(String[] args) {
        PoligonoIrreg poligono = new PoligonoIrreg();
        for (int i = 0; i < 7; i++) {
            double x = (Math.random() * 200) - 100;
            double y = (Math.random() * 200) - 100;
            poligono.anadeVertice(new Coordenada(x, y));
        }
        System.out.println(poligono);
        poligono.ordenaVertices();
        System.out.println("Los vertices del poligono ordenados por magnitud son:");
        System.out.println(poligono);
    }
}
