import collections.DynamicQueue;
import collections.StaticQueue;

public class App {
    public static void main(String[] args) throws Exception {
        DynamicQueue<String> minhaFila = new DynamicQueue();

        minhaFila.enqueue("Lou");
        minhaFila.enqueue("Guilherme");
        minhaFila.enqueue("Valentim");
        minhaFila.enqueue("Teresa");
        System.out.println(minhaFila);
        System.out.println(minhaFila.size());
        System.out.println(minhaFila.first());
        minhaFila.dequeue();
        System.out.println(minhaFila);
        
    }
}
