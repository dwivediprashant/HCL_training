package Assignment;

public class Q1 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            if (b == 0) {
                throw new Exception("You can not divide by 0.");
            } else {
                System.out.println(a / b);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
