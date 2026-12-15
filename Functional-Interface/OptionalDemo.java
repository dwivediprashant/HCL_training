import java.util.Optional;

public class OptionalDemo {
    public static Optional<Integer> getValue() {
        return Optional.ofNullable(null);
    }

    public static void main(String[] args) {
        Optional<Integer> val = getValue();
        val.ifPresent(System.out::println);
        System.out.println(val.orElse(10));
    }
}
