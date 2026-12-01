package collection;

import java.util.*;

public class Code {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(5);// capacity=5;
        System.out.println(al.size());// size=0;
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        al.add(10);
        System.out.println(al.size());// size=9;
    }
}
