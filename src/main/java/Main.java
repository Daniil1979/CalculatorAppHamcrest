public class Main {
    public static void main(String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);        // 1 + 2 = 3
        int b = calc.minus.apply(1, 1);       // 1 - 1 = 0

        if (calc.isNotZero.test(b)) {
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);
        } else {
            System.out.println("ОШИБКА: На ноль делить нельзя!");
            calc.println.accept(0);
        }

        int safeResult = calc.devide.apply(a, b);
        System.out.print("Результат деления (безопасный): ");
        calc.println.accept(safeResult);

        System.out.print("4 в квадрате: ");
        calc.println.accept(calc.pow.apply(4)); // 4 * 4 = 16
        System.out.print("Модуль числа -7: ");
        calc.println.accept(calc.abs.apply(-7)); // |-7| = 7
        System.out.print("Число 5 положительное? ");
        calc.println.accept(calc.isPositive.test(5) ? 1 : 0); // true → 1
        System.out.print("Число 3 не равно нулю? ");
        calc.println.accept(calc.isNotZero.test(3) ? 1 : 0); // true → 1
        System.out.print("3 умножить на 4: ");
        calc.println.accept(calc.multiply.apply(3, 4)); // 3 * 4 = 12
    }
}
