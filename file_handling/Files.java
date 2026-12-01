package file_handling;

import java.io.*;

public class Files {
    public static void main(String[] args) {
        File myFile = new File("abc.txt");
        try {
            System.out.println(myFile.createNewFile());// true or false if file exists already then false
            System.out.println(myFile.getName());
            System.out.println(myFile.exists());
            System.out.println(myFile.length());
            System.out.println(myFile.getAbsolutePath());
            System.out.println(myFile.getPath());

            FileWriter fw = new FileWriter("abc.txt");// if file not then it create also
            // fw.write("Hello world");
            // fw.close();
            fw.write("Hello Bhopal");
            fw.close();
            // FileWriter fw2 = new FileWriter("abc.txt");
            // fw2.write("uydhuh");
            // fw2.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
