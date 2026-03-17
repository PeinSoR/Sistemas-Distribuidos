public class TrianguloEq extends Figura {

    private double lado;

    public TrianguloEq(Coordenada centro, double lado) {
        super(centro, 3);
        this.lado = lado;

        double cx = centro.abcisa();
        double cy = centro.ordenada();

        double altura = (Math.sqrt(3) / 2) * lado;

        // Vértice superior
        vertices[0] = new Coordenada(cx, cy + (2.0/3.0) * altura);

        // Vértice inferior izquierdo
        vertices[1] = new Coordenada(cx - lado / 2, cy - (1.0/3.0) * altura);

        // Vértice inferior derecho
        vertices[2] = new Coordenada(cx + lado / 2, cy - (1.0/3.0) * altura);
    }

    @Override
    public double area() {
        return (Math.sqrt(3) / 4) * lado * lado;
    }
}
