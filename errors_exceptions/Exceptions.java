import java.util.*;

class Exceptions {

    public static void main(String[] args) {
        // Error example
        try {

            int[] arr = new int[Integer.MAX_VALUE];// out of memory error

        } catch (Throwable e) {

            System.out.println("Error is : " + e);
        }
        System.out.println("hello");

    }
}
