import java.util.function.*;;

@FunctionalInterface
interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

public class Func_Interface {
    public static void main(String[] args) {
        // function : one input , one output
        Function<Integer, Integer> sq = x -> x * x;
        System.out.println(sq.apply(5));
        // custom function interface : customized input(3)
        TriFunction<Integer, Integer, Integer, Integer> threeSum = (a, b, c) -> a + b + c;
        System.out.println(threeSum.apply(2, 1, 1));
        // consumer : one input , 0 output
        Consumer<String> cons = name -> System.out.println("hello! " + name);
        cons.accept("prashant");
        // Predicate : one input , boolean output
        Predicate<Integer> isAdult = age -> age >= 18 ? true : false;
        System.out.println(isAdult.test(20));
        // Supplier : 0 inp , 1 output
        Supplier<String> greet = () -> "hello!";
        System.out.println(greet.get());

        // FUNCTION COMPOSITION
        // function : andThen() : left to right execute, compose() : r to l exe
        // Eg 1 :
        // Traditional way
        Function<Integer, Integer> calc = x -> (x * x) + 5;
        System.out.println(calc.apply(5));
        // using func composition
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> add5 = x -> x + 5;
        System.out.println(square.andThen(add5).apply(5));// left to right order of exec
        System.out.println(add5.compose(square).apply(5));// right to left

        // Predicate : or(),and(),negate()
        Predicate<Integer> isEven = x -> x % 2 == 0;
        Predicate<Integer> isMultipleOf3 = x -> x % 3 == 0;
        System.out.println(isEven.and(isMultipleOf3).test(33));
        System.out.println(isEven.or(isMultipleOf3).test(33));
        System.out.println(isEven.negate().test(10));

        // Consumer : andThen()
        Consumer<String> toUpper = name -> System.out.println(name.toUpperCase());// using lambda exp
        Consumer<String> print = System.out::println;// using method reference
        toUpper.andThen(print).accept("Prashnat");

    }
}
