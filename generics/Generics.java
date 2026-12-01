package generics;

public class Generics {
    public static void main(String[] args) {
        // upcasting : implicitly
        String str = "Hello";
        Object obj = str;// object is parent class of string
        System.out.println(obj);
        // downcasting : manually
        Object obj2 = 10;
        int num = (int) obj2;// Object is parent of Integer is parent of int
        System.out.println(num);

    }
}