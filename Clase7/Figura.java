public abstract class Figura implements Desplazable {
    protected Coordenada centro;
    protected Coordenada[] vertices;
    public Figura(Coordenada centro, int numVertices) {
        this.centro = centro;
        this.vertices = new Coordenada[numVertices];
    }
    public Coordenada getCentro() {
        return centro;
    }
    public Coordenada[] getVertices() {
        return vertices;
    }
    // Método abstracto
    public abstract double area();
    // Implementación del desplazamiento
    @Override
    public void desplazar(double dx, double dy) {
        centro.desplazar(dx, dy);

        for (int i = 0; i < vertices.length; i++) {
            vertices[i].desplazar(dx, dy);
        }
    }
}
