package file_handling;

import java.io.*;

public class Files2 {
    public static void main(String[] args) throws IOException {
        File f = new File("xyz.txt");
        f.createNewFile();
        FileWriter fw = new FileWriter(f.getName(), false);// 2nd argu true:append false:rewrite
        fw.write("I am prashant");
        fw.write("\nFrom Bhopal");
        fw.close();
        FileReader fr = new FileReader(f.getName());// in argu there should be existing file
        // System.out.println((char) fr.read());// read : read char by char
        // System.out.println((char) fr.read());
        // System.out.println((char) fr.read());
        // System.out.println((char) fr.read());
        // System.out.println((char) fr.read());
        int n = fr.read();
        // System.out.println(n);
        while (n != -1) {
            System.out.println((char) n);
            n = fr.read();
        }
    }
}
