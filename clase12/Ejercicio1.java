import java.util.ArrayList;
import java.util.Iterator;
public class Ejercicio1 {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java Main <n> <m>");
            return;
        }
        int n = Integer.parseInt(args[0]);
        int m = Integer.parseInt(args[1]);
        ArrayList<ArrayList<String>> arregloListas = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ArrayList<String> listaCURPs = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                listaCURPs.add(getCURP());
            }
            arregloListas.add(listaCURPs);
        }
        System.out.println("Contenido de todas las listas:");
        for (int i = 0; i < arregloListas.size(); i++) {
            System.out.println("Lista " + (i + 1) + ": " + arregloListas.get(i));
        }
        System.out.println("\nListas ordenadas:");
        for (int i = 0; i < arregloListas.size(); i++) {
            System.out.println("Lista " + (i + 1));
            ordenarEImprimir(arregloListas.get(i));
        }
    }
    public static void ordenarEImprimir(ArrayList<String> listaOriginal) {
        ArrayList<String> listaOrdenada = new ArrayList<>();
        for (String nuevaCURP : listaOriginal) {
            if (listaOrdenada.isEmpty()) {
                listaOrdenada.add(nuevaCURP);
            } else {
                Iterator<String> it = listaOrdenada.iterator();
                int posicion = 0;
                boolean insertado = false;
                while (it.hasNext()) {
                    String actual = it.next();
                    String prefijoNueva = nuevaCURP.substring(0, 4);
                    String prefijoActual = actual.substring(0, 4);
                    if (prefijoNueva.compareTo(prefijoActual) < 0) {
                        listaOrdenada.add(posicion, nuevaCURP);
                        insertado = true;
                        break;
                    }
                    posicion++;
                }
                if (!insertado) {
                    listaOrdenada.add(nuevaCURP);
                }
            }
        }

        System.out.println(listaOrdenada);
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