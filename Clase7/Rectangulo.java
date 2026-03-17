public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(Coordenada centro, double base, double altura) {
        super(centro, 4);
        this.base = base;
        this.altura = altura;

        double cx = centro.abcisa();
        double cy = centro.ordenada();

        double mitadBase = base / 2;
        double mitadAltura = altura / 2;

        // Vértices en sentido horario
        vertices[0] = new Coordenada(cx - mitadBase, cy + mitadAltura); // superior izquierdo
        vertices[1] = new Coordenada(cx + mitadBase, cy + mitadAltura); // superior derecho
        vertices[2] = new Coordenada(cx + mitadBase, cy - mitadAltura); // inferior derecho
        vertices[3] = new Coordenada(cx - mitadBase, cy - mitadAltura); // inferior izquierdo
    }

    @Override
    public double area() {
        return base * altura;
    }
}
