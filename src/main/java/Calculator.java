import java.util.function.*;

public class Calculator {
    public static final Supplier<Calculator> instance = Calculator::new;

    public final BinaryOperator<Integer> plus = (x, y) -> x + y;
    public final BinaryOperator<Integer> minus = (x, y) -> x - y;
    public final BinaryOperator<Integer> multiply = (x, y) -> x * y;
    public final BinaryOperator<Integer> devide = (x, y) -> y != 0 ? x / y : 0;
    public final UnaryOperator<Integer> pow = x -> multiply.apply(x, x); // ← используем multiply
    public final UnaryOperator<Integer> abs = x -> x > 0 ? x : -x;
    public final Predicate<Integer> isPositive = x -> x > 0;
    public final Predicate<Integer> isNotZero = x -> x != 0;
    public final Consumer<Integer> println = System.out::println;
}