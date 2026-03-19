import java.util.*;

public class deque {
    public static void main(String[] args) throws Exception {
        Deque<Integer> dq = new LinkedList<>();
        dq.add(10);
        dq.add(30);
        dq.addLast(20);
        dq.addFirst(5);
        System.out.println(dq);
        System.out.println(dq.removeFirst());
        System.out.println(dq);
        System.out.println(dq.removeLast());
        System.out.println(dq);
    }
}
