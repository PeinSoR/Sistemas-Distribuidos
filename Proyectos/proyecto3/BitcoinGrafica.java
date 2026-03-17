/*
Proyecto 3
Nombre: Huesca Laureano Josue Alejandro
Grupo: 7CM4
*/

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class BitcoinGrafica extends JPanel implements Runnable{
    ArrayList<Data> datos = new ArrayList<>();
    int indice = 0;
    double minPrecio = Double.MAX_VALUE;
    double maxPrecio = Double.MIN_VALUE;

    public BitcoinGrafica(){
        cargarDatos();
    }

    void cargarDatos(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("datos.dat"));
            String linea;
            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(",");

                String tiempo = partes[0];
                double precio = Double.parseDouble(partes[1]);

                datos.add(new Data(tiempo, precio));

                if(precio < minPrecio) minPrecio = precio;
                if(precio > maxPrecio) maxPrecio = precio;
            }
            br.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void run(){
        while(indice < datos.size()) {

            try {

                Data d = datos.get(indice);

                PrintWriter pw = new PrintWriter(new FileWriter("estado.txt"));
                pw.println(d.tiempo + "," + d.precio);
                pw.close();

                indice++;

                repaint();

                Thread.sleep(1000);

            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int w = getWidth();
        int h = getHeight();

        g2.drawLine(50, h-50, w-50, h-50);
        g2.drawLine(50, 50, 50, h-50);

        g2.drawString("Tiempo", w/2, h-20);
        g2.drawString("Precio USD", 10, 40);

        int prevX = -1;
        int prevY = -1;

        for(int i=0;i<indice;i++) {

            Data d = datos.get(i);

            int x = 50 + i*2;

            double normal = (d.precio - minPrecio) / (maxPrecio - minPrecio);

            int y = (int)((h-100)*(1-normal))+50;

            if(prevX != -1) {

                g2.drawLine(prevX, prevY, x, y);

            }

            prevX = x;
            prevY = y;
        }
    }
    public static void main(String[] args){
        JFrame frame = new JFrame("Bitcoin");
        BitcoinGrafica grafica = new BitcoinGrafica();
        frame.add(grafica);
        frame.setSize(800,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        new Thread(grafica).start();
    }
}