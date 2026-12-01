package generics;
// class Parent {

import java.util.ArrayList;

//     Parent() {
//         System.out.println("P");
//     }
// }

// class Child extends Parent {
//     Child() {
//         System.out.println("C");
//     }
// }

class A {
    static void ping() {
        System.out.println("A");
    }
}

class B extends A {
    static void ping() {
        System.out.println("B");
    }
}

class Animal {
    void sound() {
        System.out.println("Animal sounding...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

class Test {
    // static int fun() {
    // try {
    // return 10;
    // } finally {
    // // TODO: handle exception
    // return 20;
    // }
    // }
    public static void fun(ArrayList<?> list) {
        for (Object l : list) {
            System.out.println(l.getClass().getName());
        }
    }

    public static void main(String[] args) {
        // new Child();
        // System.out.println(fun());
        // A obj = new B();
        // obj.ping();

        // Wildcards
        ArrayList<Animal> aList = new ArrayList<>();
        aList.add(new Animal());
        ArrayList<Dog> dList = new ArrayList<>();
        dList.add(new Dog());
        fun(aList);
        fun(dList);
    }
}
