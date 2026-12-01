package Assignment;

public class Q3 {
    public static void main(String[] args) {
        String str = null;
        try {
            System.out.println(str.length());
        } catch (Exception e) {
            System.out.println("The string has no value");
        }
    }
}
