package file_handling.assignment;

import java.io.*;

public class Que {
    public static void main(String[] args) throws Exception {
        // q1
        File f = new File("student.txt");
        System.out.println(f.exists());
        System.out.println("File creation status : " + f.createNewFile());

        // q2
        System.out.println(f.getAbsolutePath());
        System.out.println(f.getName());
        System.out.println(f.getPath());

        // q3
        FileWriter fw = new FileWriter("message.txt", true);
        fw.write("Welcome to file handling.");
        fw.append("Stored in another folder");
        fw.close();

        // q4
        File f2 = new File("notes.txt");
        if (!f2.exists()) {
            System.out.println(f2.createNewFile());
        }
        FileWriter fw2 = new FileWriter(f2.getName());
        fw2.write("Hello , My name is Prashant");
        fw2.close();
        FileReader fr2 = new FileReader(f2.getName());
        int n = fr2.read();
        while (n != -1) {
            System.out.println((char) n);
            n = fr2.read();
        }
        fr2.close();
    }
}
