/*
PROYECTO 2
Nombre: Huesca Laureano Josue Alejandro
Grupo: 7CM4
*/
import java.awt.*;
import java.util.Random;
public class Cuadrado {
    double x, y;
    double vx, vy;
    int size;
    int colisiones;
    double masa;
    Color color;

    public Cuadrado(int x, int y, int size, Color color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;

        Random r = new Random();
        vx = r.nextDouble() * 6 - 3;
        vy = r.nextDouble() * 6 - 3;

        colisiones = 10;
        masa = size * size;
    }

    public void mover() {
        x += vx;
        y += vy;
    }

    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect((int)x, (int)y, size, size);
    }

    public void rebotar(int ancho, int alto) {
        if (x <= 0 || x + size >= ancho) vx *= -1;
        if (y <= 0 || y + size >= alto) vy *= -1;
    }

    public void reducir() {
        size -= 3;
        masa = size * size;
        colisiones--;
    }

    public boolean vivo() {
        return colisiones > 0 && size > 5;
    }
}