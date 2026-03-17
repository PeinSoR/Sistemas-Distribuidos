/*
Proyecto 3
Nombre: Huesca Laureano Josue Alejandro
Grupo: 7CM4
*/

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.*;
import com.googlecode.lanterna.terminal.*;

import java.io.*;

public class LanternaTrader implements Runnable {

    String hora = "--";
    double precio = 0;

    double inversion = 0;

    double dolaresGastados = 0;
    double comisionCompra = 0;
    double btcRecibido = 0;

    double precioCompra = 0;
    double precioVenta = 0;

    double btcVendido = 0;
    double comisionVenta = 0;
    double dolaresRecibidos = 0;

    double ganancia = 0;

    boolean comprado = false;
    boolean vendido = false;
    public void run() {
        while(true) {
            try {
                File f = new File("estado.txt");
                if(f.exists()) {
                    BufferedReader br = new BufferedReader(new FileReader(f));
                    String linea = br.readLine();
                    if(linea != null) {
                        String[] p = linea.split(",");
                        hora = p[0];
                        precio = Double.parseDouble(p[1]);
                    }
                    br.close();
                }
                Thread.sleep(1000);
            } catch(Exception e) {}
        }
    }

    public static void main(String[] args) throws Exception {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        Terminal terminal = factory.createTerminal();
        Screen screen = new TerminalScreen(terminal);
        screen.startScreen();
        LanternaTrader t = new LanternaTrader();
        new Thread(t).start();
        while(true) {
            screen.clear();
            TextGraphics tg = screen.newTextGraphics();
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(2,1,"Precio del Bitcoin: USD$ " + String.format("%.2f", t.precio));

            tg.setForegroundColor(TextColor.ANSI.BLUE);
            tg.putString(2,2,"Fecha: 2026");
            tg.putString(2,3,"Hora: " + t.hora);

            tg.setForegroundColor(TextColor.ANSI.YELLOW);
            tg.putString(2,4,"Monto a invertir: USD$ " + String.format("%.2f", t.inversion));

            tg.setForegroundColor(TextColor.ANSI.GREEN);
            tg.putString(2,5,"Desglose de la operación de COMPRA");

            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(2,7,"Cantidad de dólares gastados: USD$ " + String.format("%.2f", t.dolaresGastados));
            tg.putString(2,8,"Comisión (1.5%): USD$ " + String.format("%.2f", t.comisionCompra));
            tg.putString(2,9,"Precio del Bitcoin en el momento de la compra: USD$ " + String.format("%.2f", t.precioCompra));

            tg.setForegroundColor(TextColor.ANSI.YELLOW);
            tg.putString(2,10,"Bitcoin recibido: BTC " + String.format("%.8f", t.btcRecibido));

            tg.setForegroundColor(TextColor.ANSI.RED);
            tg.putString(2,12,"Desglose de la operación de VENTA");

            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(2,13,"Cantidad de Bitcoin vendido: BTC " + String.format("%.8f", t.btcVendido));
            tg.putString(2,14,"Comisión (1.5%): USD$ " + String.format("%.2f", t.comisionVenta));
            tg.putString(2,15,"Precio del Bitcoin en el momento de la venta: USD$ " + String.format("%.2f", t.precioVenta));

            tg.setForegroundColor(TextColor.ANSI.YELLOW);
            tg.putString(2,16,"Dólares recibidos: USD$ " + String.format("%.2f", t.dolaresRecibidos));

            if(t.ganancia >= 0){
                tg.setForegroundColor(TextColor.ANSI.GREEN);
            } else {
                tg.setForegroundColor(TextColor.ANSI.RED);
            }
            tg.putString(2,18,"Total de ganancias: USD$ " + String.format("%.2f", t.ganancia));
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(2,21,"1.- Introducir el monto de inversión");
            tg.putString(2,22,"2.- Iniciar la compra de Bitcoin");
            tg.putString(2,23,"3.- Iniciar la venta de Bitcoin");
            tg.putString(2,24,"Ingresa una opción:");
            screen.refresh();
            KeyStroke key = screen.readInput();
            if(key.getCharacter() != null) {
                char c = key.getCharacter();
                if(c == '1') {
                    String entrada = "";
                    while(true){
                        screen.clear();
                        TextGraphics tg2 = screen.newTextGraphics();
                        tg2.putString(2,2,"Introduce el monto (max 100000): ");
                        tg2.putString(2,4,entrada);
                        screen.refresh();
                        KeyStroke k = screen.readInput();
                        if(k.getKeyType() == KeyType.Enter){
                            break;
                        }
                        if(k.getKeyType() == KeyType.Backspace){
                            if(entrada.length() > 0){
                                entrada = entrada.substring(0,entrada.length()-1);
                            }
                        } else if(k.getCharacter() != null){
                            char ch = k.getCharacter();
                            if(Character.isDigit(ch) || ch == '.'){
                                entrada += ch;
                            }
                        }
                    }
                    if(!entrada.isEmpty()){
                        double monto = Double.parseDouble(entrada);
                        if(monto <= 100000){
                            t.inversion = monto;
                        }
                    }
                }
                if(c == '2' && !t.comprado && t.inversion > 0) {
                    t.precioCompra = t.precio;
                    t.dolaresGastados = t.inversion;
                    t.comisionCompra = t.inversion * 0.015;
                    double usd = t.inversion - t.comisionCompra;
                    t.btcRecibido = usd / t.precioCompra;
                    t.comprado = true;
                }
                if(c == '3' && t.comprado && !t.vendido) {
                    t.precioVenta = t.precio;
                    t.btcVendido = t.btcRecibido;
                    double usd = t.btcVendido * t.precioVenta;
                    t.comisionVenta = usd * 0.015;
                    t.dolaresRecibidos = usd - t.comisionVenta;
                    t.ganancia = t.dolaresRecibidos - t.inversion;
                    t.vendido = true;
                }
            }
        }
    }
}
