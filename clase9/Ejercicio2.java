import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio2 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Uso: java Ejercicio2 <cantidad>");
            return;
        }
        int n = Integer.parseInt(args[0]);

        ArrayList<String> listaCURPs = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String nuevaCURP = getCURP();
            System.out.println("Nueva CURP generada: " + nuevaCURP);
            if (listaCURPs.isEmpty()) {
                listaCURPs.add(nuevaCURP);
            } else {
                Iterator<String> it = listaCURPs.iterator();
                int posicion = 0;
                boolean insertado = false;

                while (it.hasNext()) {
                    String actual = it.next();

                    String prefijoNueva = nuevaCURP.substring(0, 4);
                    String prefijoActual = actual.substring(0, 4);
                    if (prefijoNueva.compareTo(prefijoActual) < 0) {
                        listaCURPs.add(posicion, nuevaCURP);
                        insertado = true;
                        break;
                    }
                    posicion++;
                }
                if (!insertado) {
                    listaCURPs.add(nuevaCURP);
                }
            }
            System.out.println("La lista de CURPs es:");
            System.out.println(listaCURPs);
            System.out.println();
        }
    }

    static String getCURP() {
        String Letra = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Numero = "0123456789";
        String Sexo = "HM";
        String Entidad[] = {"AS","BC","BS","CC","CS","CH","CL","CM","DF","DG",
                "GT","GR","HG","JC","MC","MN","MS","NT","NL","OC",
                "PL","QT","QR","SP","SL","SR","TC","TL","TS","VZ",
                "YN","ZS"};

        int indice;
        StringBuilder sb = new StringBuilder(18);

        for (int i = 0; i < 4; i++) {
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }
        for (int i = 0; i < 6; i++) {
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }
        indice = (int) (Sexo.length() * Math.random());
        sb.append(Sexo.charAt(indice));

        sb.append(Entidad[(int)(Math.random() * 32)]);

        for (int i = 0; i < 3; i++) {
            indice = (int) (Letra.length() * Math.random());
            sb.append(Letra.charAt(indice));
        }
        for (int i = 0; i < 2; i++) {
            indice = (int) (Numero.length() * Math.random());
            sb.append(Numero.charAt(indice));
        }
        return sb.toString();
    }
}