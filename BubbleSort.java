import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BubbleSort {

    public List<Integer> leerDatos(String rutaArchivo) {
        List<Integer> numeros = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea = reader.readLine();
            if (linea != null && !linea.isEmpty()) {
                String[] valores = linea.split(" ");
                for (String valor : valores) {
                    numeros.add(Integer.parseInt(valor.trim()));
                }
            }
        } catch (IOException e) {
            System.out.println("EROOOOOOOOOOR");
        } catch (NumberFormatException e) {
            System.out.println("Nomas pon numeros");
        }
        
        return numeros;
    }

    public void imprimirLista(List<Integer> lista) {
        System.out.println(lista);
    }

    public void sort(List<Integer> lista) {
    }
}