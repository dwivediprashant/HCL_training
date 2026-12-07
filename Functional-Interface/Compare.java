import java.util.*;

class Student {// implemets Comparable<Student>
    String name;
    int roll;
    int marks;

    Student(String name, int roll, int marks) {
        this.name = name;
        this.marks = marks;
        this.roll = roll;
    }

    // sorted by name
    // @Override
    // public int compareTo(Student s) {
    // return this.name.compareTo(s.name);
    // }

}

// sort by name
class SortByName implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

// sort by marks
class SortByMarks implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.marks, s2.marks);
    }
}

// sort by roll
class SortByRoll implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.roll, s2.roll);

    }
}

public class Compare {

    public static void main(String[] args) {
        List<Student> li = new ArrayList<>();
        Student s1 = new Student("prashnat", 101, 78);
        Student s2 = new Student("hari", 107, 70);
        Student s3 = new Student("ram", 106, 78);
        Student s4 = new Student("shyam", 102, 80);
        li.add(s1);
        li.add(s2);
        li.add(s3);
        li.add(s4);

        // Collections.sort(li);
        // for (Student s : li) {
        // System.out.println(s.name);
        // }
        // SortByName c1 = new SortByName();
        // SortByMarks c2 = new SortByMarks();
        SortByRoll c3 = new SortByRoll();
        Collections.sort(li, c3);
        for (Student s : li) {
            System.out.println(s.name + " " + s.marks + " " + s.roll);
        }

    }
}
