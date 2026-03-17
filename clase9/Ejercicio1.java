import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {
    static int num;
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java Main <cantidad> <sexo(H/M)>");
            return;
        }
        num = Integer.parseInt(args[0]);
        char sexoEliminar = args[1].toUpperCase().charAt(0);

        ArrayList<String> listaCURPs = new ArrayList<>();

        for (int i = 0; i < num; i++) {
            listaCURPs.add(getCURP());
        }

        System.out.println("CURPs generadas:");
        for (String curp : listaCURPs) {
            System.out.println(curp);
        }

        Iterator<String> it = listaCURPs.iterator();

        while (it.hasNext()) {
            String curp = it.next();
            if (curp.charAt(10) == sexoEliminar) {
                it.remove();
            }
        }

        System.out.println("\nCURPs después de eliminar sexo " + sexoEliminar + ":");
        for (String curp : listaCURPs) {
            System.out.println(curp);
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