import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class PoligonoIrreg {
    private ArrayList<Coordenada> vertices;
    public PoligonoIrreg() {
        vertices = new ArrayList<>();
    }
    public void anadeVertice(Coordenada c) {
        vertices.add(c);
    }
    public void ordenaVertices() {
        Collections.sort(vertices, new Comparator<Coordenada>() {
            @Override
            public int compare(Coordenada c1, Coordenada c2) {
                return Double.compare(c1.getMagnitud(), c2.getMagnitud());
            }
        });
    }
    @Override
    public String toString() {
        String resultado = "Los vertices del poligono son:\n";
        for (Coordenada c : vertices) {
            resultado += c + "\n";
        }
        resultado += "Vertices totales: " + vertices.size() + "\n";
        return resultado;
    }
}

