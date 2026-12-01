package collection;

public class CollectionFramework {
    // normal class A
    static class A {
        int a;

        A(int a) {
            this.a = a;
        }

        int result() {
            return a;
        }
    }

    // generic class of A
    static class GenA<T> {
        T a;

        GenA(T a) {
            this.a = a;
        }

        T result() {
            return a;
        }

    }

    public static void main(String[] args) {
        A a = new A(10);
        System.out.println(a.result());
        GenA<Integer> x = new GenA<>(10);// why we can not GenA<int> ?
        GenA<Float> y = new GenA<>(10.0f);// why we can not GenA<float> ?
        GenA<Character> z = new GenA<>('z');// why we can not GenA<char> ?
        // TYPE ERASURE
        // Because when generic code compiles then T(generic symbol) replaced with
        // Object thus generic class only compatible with object
        // not primitive(int,float,char...)

        // Unsafe/unchecked but it works
        GenA obj = new GenA(20);
        System.out.println(obj.result());

        // extends : same->same eg interface extends interface, class extends class
        // implemnts: different eg class implements interface

    }
}
