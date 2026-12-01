package collection.Assignment;

import java.util.LinkedList;

public class Q3 {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addFirst(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.addFirst(70);
        ll.addFirst(60);
        for (int i = 0; i < ll.size(); i++) {
            System.out.println(ll.get(i));
        }
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
    }
}
