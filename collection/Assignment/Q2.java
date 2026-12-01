package collection.Assignment;

import java.util.HashSet;

public class Q2 {
    public static HashSet<Integer> union(HashSet<Integer> set1, HashSet<Integer> set2) {
        HashSet<Integer> set = new HashSet<>(set1);
        set.addAll(set2);
        return set;
    }

    public static HashSet<Integer> intersection(HashSet<Integer> set1, HashSet<Integer> set2) {
        HashSet<Integer> set = new HashSet<>(set1);
        set.retainAll(set2);
        return set;
    }

    public static HashSet<Integer> difference(HashSet<Integer> set1, HashSet<Integer> set2) {
        HashSet<Integer> set = new HashSet<>(set1);
        set.removeAll(set2);
        return set;
    }

    public static void main(String[] args) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        set1.add(10);
        set1.add(-2);
        set1.add(40);
        set2.add(40);
        set2.add(20);
        set2.add(100);
        set2.add(-2);
        System.out.println(union(set1, set2));
        System.out.println(intersection(set1, set2));
        System.out.println(difference(set1, set2));
        System.out.println(difference(set2, set1));
    }
}
