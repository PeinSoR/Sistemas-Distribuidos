public class PoligonoIrreg {
    private Coordenada[] vertices;
    public PoligonoIrreg(int numVertices) {
        if (numVertices < 3) {
            throw new IllegalArgumentException("Un polígono debe tener al menos 3 vértices.");
        }
        vertices = new Coordenada[numVertices];
        double LIMITE = 10.0;
        for (int i = 0; i < vertices.length; i++) {
            double x = (Math.random() * 2 - 1) * LIMITE;
            double y = (Math.random() * 2 - 1) * LIMITE;
            vertices[i] = new Coordenada(x, y);
        }
    }
    public void modificaVertice(int n, Coordenada nueva) {
        if (nueva == null) {
            throw new IllegalArgumentException("La coordenada nueva no puede ser null.");
        }
        if (n < 0 || n >= vertices.length) {
            throw new IllegalArgumentException("Índice de vértice fuera de rango: " + n);
        }
        vertices[n] = new Coordenada(nueva.abcisa(), nueva.ordenada());
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("PoligonoIrreg con " + vertices.length + " vertices:\n");
        for (int i = 0; i < vertices.length; i++) {
            sb.append("v").append(i).append(" = ").append(vertices[i]).append("\n");
        }
        return sb.toString();
    }
}
