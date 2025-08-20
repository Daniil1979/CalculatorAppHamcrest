import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = Calculator.instance.get();
    }

    @Test
    public void testPlus_validArguments_returnsSum() {
        // when:
        int result = calc.plus.apply(5, 3);
        // then:
        assertThat(result, equalTo(8));
        assertThat(result, greaterThan(7));
        assertThat(result, lessThan(9));
    }

    @Test
    public void testDevide_byZero_returnsZero() {
        int result = calc.devide.apply(10, 0);
        assertThat(result, is(0));
        assertThat(result, not(greaterThan(0)));
    }

    @Test
    public void testDevide_byNonZero_returnsCorrectDivision() {
        int result = calc.devide.apply(10, 2);
        assertThat(result, equalTo(5));
    }

    @Test
    public void testPow_positiveNumber_returnsSquare() {
        int result = calc.pow.apply(4);
        assertThat(result, equalTo(16));
    }

    @Test
    public void testAbs_negativeNumber_returnsPositive() {
        int result = calc.abs.apply(-7);
        assertThat(result, equalTo(7));
        assertThat(result, allOf(greaterThan(5), lessThan(10)));
    }

    @Test
    public void testAbs_positiveNumber_returnsSame() {
        int result = calc.abs.apply(5);
        assertThat(result, equalTo(5));
    }

    @Test
    public void testIsPositive_positiveNumber_returnsTrue() {
        boolean result = calc.isPositive.test(5);
        assertThat(result, is(true));
    }

    @Test
    public void testIsPositive_negativeNumber_returnsFalse() {
        boolean result = calc.isPositive.test(-3);
        assertThat(result, is(false));
    }

    @Test
    public void testIsNotZero_nonZero_returnsTrue() {
        boolean result = calc.isNotZero.test(10);
        assertThat(result, is(true));
    }

    @Test
    public void testIsNotZero_zero_returnsFalse() {
        boolean result = calc.isNotZero.test(0);
        assertThat(result, is(false));
    }

    //тесты с фичами Hamcrest

    @Test
    public void testMultipleCalculations_shouldMatchExpectedResults() {
        List<Integer> inputs = Arrays.asList(1, -2, 3, 0, -5);
        List<Integer> expectedSquares = Arrays.asList(1, 4, 9, 0, 25);
        List<Integer> actualSquares = inputs.stream()
                .map(calc.pow)
                .toList();
        assertThat(actualSquares, hasSize(5));
        assertThat(actualSquares, containsInAnyOrder(0, 1, 4, 9, 25));
        assertThat(actualSquares, everyItem(greaterThanOrEqualTo(0))); // квадраты чисел >= 0
    }

    @Test
    public void testMultipleResults_areAllPositive() {
        int[] inputs = {1, 2, 3, 4, 5};
        var results = Arrays.stream(inputs)
                .map(x -> calc.pow.apply(x)) // числа в квадрате: 1, 4, 9, 16, 25
                .boxed()
                .toList();
        assertThat(results, everyItem(greaterThan(0)));
        assertThat(results, hasItems(1, 4, 9));
        assertThat(results, hasSize(5));
    }
}