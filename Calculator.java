package IT25102552Lab1Q5;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        int part1 = calc.multiply(3, 4);
        int part2 = calc.multiply(5, 7);
        int sum = calc.add(part1, part2);
        int answer1 = calc.square(sum);

        System.out.println("1. Result of (3 * 4 + 5 * 7)^2 = " + answer1);

        int sumLeft = calc.add(4, 7);
        int squareLeft = calc.square(sumLeft);

        int sumRight = calc.add(8, 3);
        int squareRight = calc.square(sumRight);

        int answer2 = calc.add(squareLeft, squareRight);

        System.out.println("2. Result of (4 + 7)^2 + (8 + 3)^2 = " + answer2);
    }
}