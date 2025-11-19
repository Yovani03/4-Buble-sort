import java.util.List;

public class MainBubbleSort {

    public static void main(String[] args) {
        System.out.println("Bubble sort");

        BubbleSort sorter = new BubbleSort();
        
        List<Integer> lista = sorter.leerDatos("C:\\TrabajosGabriela\\4 Buble Sort\\resources\\datos.txt");
        
        System.out.println("Original: " + lista);
    }
}   