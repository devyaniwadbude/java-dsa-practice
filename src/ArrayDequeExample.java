import java.util.ArrayDeque;
import java.util.Deque;


public class ArrayDequeExample {
    public static void main(String[] args) {
        Deque<String> deque=new ArrayDeque<>();
        deque.offer("Arvind");
        deque.offer("vimal");
        deque.add("mukul");
        deque.offerFirst("Jai");
        System.out.println("After offerFirst traversal");
        for(String str:deque) {
            System.out.println(str);
        }
        deque.pollLast();
        System.out.println("afrte pollLast() traversal");
        for(String str:deque) {
            System.out.println(str);
        }
    }
}