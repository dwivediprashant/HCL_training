import java.util.stream.Stream;
import java.util.*;

public class Streams {
        public static void main(String[] args) {
                // Strreams used for data processing

                // Streams pipeline : 1. source 2. intermediate operations 3. terminal
                // operations

                // terminal op *must* be provided because streams process in vertical
                // processing(manner)

                // vertical processing means => suppose I've [12,3,45,-3,10] then all stream
                // op(intermediate + terminal) performs data wise means first 12 will pass
                // through all operations then 3 then 45 and so on

                // Due to vertical processing **LAZY EVALUATION** [or short cicuiting] happens
                // in streams this is why streams are optimized

                // Source : .stream(),Stream.of() etc
                // Intermed op : .map(Function<T,R>), .filter(Predicate<T>) etc
                // terminal op : .forEach(),.toList(), .count() , .findFirst() etc
                List<Integer> list = Stream.of(12, 10, -4, 30)// source
                                .filter(x -> x > 0)// intermed
                                .map(x -> x * x)// intermd
                                .toList();// terminal

                list.forEach(System.out::println);// intermed

                // Methods in Streams
                List<List<Integer>> li = new ArrayList<>(List.of(
                                List.of(4, 3, 5, 6),
                                List.of(10, 1, 2),
                                List.of(10, 1, 20, 11, 10)));

                // li.stream()
                // .map(l -> l)
                // .forEach(System.out::println);
                long x = li.stream()
                                .map(l -> l.stream())
                                .count();

                long y = li.stream()
                                .flatMap(m -> m.stream())
                                .count();
                System.out.println(x);
                System.out.println(y);

        }
}
