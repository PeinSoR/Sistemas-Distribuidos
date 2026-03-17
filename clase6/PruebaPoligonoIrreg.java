public class PruebaPoligonoIrreg {
    public static void main(String[] args) {
        // polígono de 7 vértices
        PoligonoIrreg p = new PoligonoIrreg(7);
        System.out.println("Poligono original:");
        System.out.println(p);
        // Modificar un vértice
        Coordenada nueva = new Coordenada(2.5, -7.3);
        p.modificaVertice(3, nueva);

        System.out.println("Poligono despues de modificar el vertice 3:");
        System.out.println(p);
    }
}
