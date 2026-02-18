import java.util.Iterator;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class EliminarVocal {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<String> palabras = new ArrayList<>();

        System.out.println("Introduce palabras (0 para finalizar)");
        while (true) {
            String entrada = scanner.nextLine();
            if (entrada.equals("0")){
                break;
            }
            palabras.add(entrada);
        }


        System.out.println("Pon la vocal a eliminar: ");
        char vocal = scanner.nextLine().toLowerCase().charAt(0);

        Iterator<String> it = palabras.iterator();
        while (it.hasNext()) {
            String palabra = it.next().toLowerCase();
            if (palabra.indexOf(vocal) != -1) {
                it.remove();
            }
        }

        System.out.println("Lista de palabras: ");
        for (String p : palabras) {
            System.out.println(p);
        }
        scanner.close();
    }
}