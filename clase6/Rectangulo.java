public class Rectangulo {
    private Coordenada superiorIzq, inferiorDer;
    public Rectangulo(){
        superiorIzq = new Coordenada(0,0);
        inferiorDer = new Coordenada(0,0);
    }
    public Rectangulo(double xSupIzq, double ySupIzq, double xInfDer, double yInfDer){
        superiorIzq = new Coordenada(xSupIzq, ySupIzq);
        inferiorDer = new Coordenada(xInfDer, yInfDer);
    }
    public Rectangulo(Coordenada superiorIzq, Coordenada inferiorDer){
        this.superiorIzq = new Coordenada(
                superiorIzq.abcisa(),
                superiorIzq.ordenada()
        );

        this.inferiorDer = new Coordenada(
                inferiorDer.abcisa(),
                inferiorDer.ordenada()
        );
    }
    public Coordenada superiorIzquierda() { return superiorIzq; }
    public Coordenada inferiorDerecha() { return inferiorDer; }
    @Override
    public String toString() {
        return "Esquina superior izquierda: " + superiorIzq +
                "\tEsquina inferior derecha: " + inferiorDer + "\n";
    }
}
