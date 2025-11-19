import java.util.List;
import java.util.Scanner;

public class MainBubbleSort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre archivo salida: ");
        String nombre = scanner.nextLine();

        BubbleSort sorter = new BubbleSort();
        
        List<Integer> lista = sorter.leerDatos("C:\\TrabajosGabriela\\4 Bubble Sort\\resources\\datos.txt");
        
        System.out.println("Original: " + lista);
        
        sorter.sort(lista);
        
        System.out.println("Ordenado: " + lista);
        
        sorter.escribirDatos("C:\\TrabajosGabriela\\4 Bubble Sort\\datosOrdenados\\" + nombre, lista);
    }
}