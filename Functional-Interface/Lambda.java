import java.util.*;

class Student {
    String name;
    int roll;
    int marks;

    Student(String name, int roll, int marks) {
        this.name = name;
        this.marks = marks;
        this.roll = roll;
    }
}

public class Lambda {
    public static void main(String[] args) {
        List<Student> li = new ArrayList<>();
        {
            Student s1 = new Student("prashnat", 101, 78);
            Student s2 = new Student("hari", 107, 70);
            Student s3 = new Student("ram", 106, 78);
            Student s4 = new Student("shyam", 102, 80);
            li.add(s1);
            li.add(s2);
            li.add(s3);
            li.add(s4);
        }

        Collections.sort(li, (s1, s2) -> s1.name.compareTo(s2.name));
        // Collections.sort(li, (s1, s2) -> s1.marks - s2.marks);
        // Collections.sort(li, (s1, s2) -> s1.roll - s2.roll);
        for (Student s : li) {
            System.out.println(s.name + " " + s.marks + " " + s.roll);
        }
    }
}
