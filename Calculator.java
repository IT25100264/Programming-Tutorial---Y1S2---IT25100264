public class Calculator {

    // 1. Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // 2. Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // 3. Method to square an integer (multiply by itself)
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        // Create an object of the Calculator class
        Calculator calc = new Calculator();

        // Expression 1: (3 * 4 + 5 * 7)^2
        // Step A: 3 * 4
        int part1 = calc.multiply(3, 4);
        // Step B: 5 * 7
        int part2 = calc.multiply(5, 7);
        // Step C: Add them together
        int sum = calc.add(part1, part2);
        // Step D: Square the result
        int result1 = calc.square(sum);
        
        System.out.println("Result 1: " + result1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        // Step A: (4 + 7)^2
        int term1 = calc.square(calc.add(4, 7));
        // Step B: (8 + 3)^2
        int term2 = calc.square(calc.add(8, 3));
        // Step C: Add them together
        int result2 = calc.add(term1, term2);

        System.out.println("Result 2: " + result2);
    }
}