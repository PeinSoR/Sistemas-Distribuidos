public class Coordenada {
    private double x;
    private double y;
    private double magnitud;
    public Coordenada(double x, double y) {
        this.x = x;
        this.y = y;
        this.magnitud = Math.sqrt(x * x + y * y);
    }
    public double getMagnitud() {
        return magnitud;
    }
    @Override
    public String toString() {
        return String.format("[%.3f, %.3f] |magnitud| = %f", x, y, magnitud);
    }
}
