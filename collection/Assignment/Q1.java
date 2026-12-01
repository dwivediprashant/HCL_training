package collection.Assignment;

import java.util.*;

public class Q1 {
    public static void printStudents(ArrayList<String> stu) {
        for (int i = 0; i < stu.size(); i++) {
            System.out.println(stu.get(i));
        }
    }

    public static void main(String[] args) {
        ArrayList<String> stu = new ArrayList<>();
        stu.add("Prashant");
        stu.add("henry");
        stu.add("eve");
        stu.add("adam");
        stu.add("shiya");
        // printStudents(stu);
        stu.remove(1);
        printStudents(stu);
        stu.remove("eve");
        printStudents(stu);
        stu.set(0, "raman");
        printStudents(stu);
        System.out.println(stu.contains("raman"));
        System.out.println(stu.contains("eve"));

    }
}
