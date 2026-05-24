import java.util.ArrayDeque;
import java.util.Deque;

public class PalindromeDeque {
    public static void main(String[] args) {
        String str="madan";
        Deque<Character> deque=new ArrayDeque<>();
        for (int i = str.length()-1; i >=0; i--) {
            deque.offerLast(str.charAt(i));
        }
        boolean isPal=true;
        while(deque.size()>1){
            if(deque.removeFirst()!=deque.removeLast()){
                isPal=false;
                break;
            }
        }
        System.out.println(isPal);
    }

}
