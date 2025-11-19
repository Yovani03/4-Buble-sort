import java.util.List;

public class MainBubbleSort {

    public static void main(String[] args) {
        System.out.println("Bubble Sort");

        BubbleSort sorter = new BubbleSort();
        
        List<Integer> lista = sorter.leerDatos("C:\\TrabajosGabriela\\4 Bubble Sort\\resources\\datos.txt");
        
        System.out.println("Original: " + lista);
        
        sorter.sort(lista);
        
        System.out.println("Ordenado: " + lista);
    }
}