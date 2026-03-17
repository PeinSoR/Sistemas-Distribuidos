/*
PROYECTO 2
Nombre: Huesca Laureano Josue Alejandro
Grupo: 7CM4
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MovimientoCuadrado extends JPanel implements ActionListener {

    private final int WIDTH = 1000;
    private final int HEIGHT = 1000;

    private final int AREA_SIM = 800;
    private final int AREA_BARRAS = 200;

    private Timer timer;
    private ArrayList<Cuadrado> cuadrados;

    public MovimientoCuadrado() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);

        cuadrados = new ArrayList<>();

        int size = 60;

        cuadrados.add(new Cuadrado(100,100,size,Color.RED));
        cuadrados.add(new Cuadrado(300,200,size,Color.BLUE));
        cuadrados.add(new Cuadrado(500,300,size,Color.GREEN));
        cuadrados.add(new Cuadrado(700,150,size,Color.YELLOW));
        cuadrados.add(new Cuadrado(200,600,size,Color.CYAN));
        cuadrados.add(new Cuadrado(600,650,size,Color.MAGENTA));

        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Marco total 1000x1000
        g.setColor(Color.WHITE);
        g.drawRect(0, 0, WIDTH - 1, HEIGHT - 1);

        // Línea separadora
        g.drawLine(0, AREA_SIM, WIDTH, AREA_SIM);

        // Dibujar cuadrados
        for (Cuadrado c : cuadrados) {
            if (c.vivo())
                c.dibujar(g);
        }

        dibujarBarras(g);
    }

    private void dibujarBarras(Graphics g) {

        int y = AREA_SIM + 30;

        for (Cuadrado c : cuadrados) {

            g.setColor(c.color);

            int total = c.colisiones;
            int anchoTotal = total * 18;

            // centramos horizontalmente
            int xInicio = (WIDTH - anchoTotal) / 2;

            for (int i = 0; i < total; i++) {
                g.fillRect(xInicio + i * 18, y, 14, 14);
            }

            y += 25;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Cuadrado c : cuadrados) {
            if (c.vivo()) {
                c.mover();
                c.rebotar(WIDTH, AREA_SIM);
            }
        }
        detectarColisiones();
        repaint();
    }

    private void detectarColisiones() {

        for (int i = 0; i < cuadrados.size(); i++) {
            for (int j = i + 1; j < cuadrados.size(); j++) {
                Cuadrado c1 = cuadrados.get(i);
                Cuadrado c2 = cuadrados.get(j);
                if (!c1.vivo() || !c2.vivo()) continue;
                if (intersectan(c1, c2)) {
                    choqueElastico(c1, c2);
                    c1.reducir();
                    c2.reducir();
                }
            }
        }
    }

    private boolean intersectan(Cuadrado a, Cuadrado b) {
        return a.x < b.x + b.size &&
                a.x + a.size > b.x &&
                a.y < b.y + b.size &&
                a.y + a.size > b.y;
    }

    private void choqueElastico(Cuadrado c1, Cuadrado c2) {
        double dx = c1.x - c2.x;
        double dy = c1.y - c2.y;
        double dist2 = dx*dx + dy*dy;
        if (dist2 == 0) return;
        double dvx = c1.vx - c2.vx;
        double dvy = c1.vy - c2.vy;
        double producto = (dvx*dx + dvy*dy) / dist2;
        double factor = (2 * c2.masa) / (c1.masa + c2.masa) * producto;

        c1.vx -= factor * dx;
        c1.vy -= factor * dy;

        dx = -dx;
        dy = -dy;

        producto = (-dvx*dx - dvy*dy) / dist2;
        factor = (2 * c1.masa) / (c1.masa + c2.masa) * producto;

        c2.vx -= factor * dx;
        c2.vy -= factor * dy;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Proyecto 2 - Colisiones");
        MovimientoCuadrado panel = new MovimientoCuadrado();
        frame.setContentPane(panel);
        frame.setSize(1000, 1000);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}