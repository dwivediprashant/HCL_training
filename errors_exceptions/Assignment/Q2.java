package Assignment;

public class Q2 {
    public static void main(String[] args) {
        try {
            int[] arr = { 10, 20, 30 };
            System.out.println(arr[5]);
        } catch (Exception e) {

            System.out.println("This position is not in the array");
        }
    }
}
