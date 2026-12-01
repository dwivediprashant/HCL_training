package polymorphism;

class A {
    void fun() {
        System.out.println("A");
    }
}

class B extends A {
    void fun() {
        System.out.println("B");
    }
}

public class Polymorphism {
    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int x, int y, int z) {
        return x + y + z;
    }

    public static int fun(int x) {
        return x;
    }

    // public static int fun(int... x) {
    // return x;
    // }

    public static void main(String[] args) {
        // compile time- 1. method overloading 2. operator overloading
        // runtime - method overriding
        // 1.method overriding
        // System.out.println(sum(10, 10));
        // System.out.println(sum(10, 20, 30));
        // 2. method overriding
        // A obj1 = new A();
        // obj1.fun();
        // A obj2 = new B();
        // obj2.fun();
        // B obj3 = new B();
        // obj3.fun();
        // B obj4 = (B) new A();//classcastexception
        // obj4.fun();
        // 3.operator overloading

    }
}
