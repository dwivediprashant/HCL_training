import java.util.function.*;
import java.util.*;;

public class Main {

    public static void main(String[] args) {
        // Predicate : one input and return boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(10));
        // Function : One input and return one
        Function<String, String> toUpper = str -> str.toUpperCase();
        System.out.println(toUpper.apply("hello"));
        // Consumer : one input and return nothing
        Consumer<String> cons = str -> System.out.println("Name is : " + str);
        cons.accept("Prashant");
        // as list
        Consumer<List<Integer>> cons2 = list -> {
            for (int x : list) {
                System.out.println(x);
            }
        };
        ArrayList<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(20);
        list.add(90);
        cons2.accept(list);

        // Supplier : no input but one output
        Supplier<String> supp = () -> {
            return "I am prashant";
        };

        System.out.println(supp.get());

    }

}