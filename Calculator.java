public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        System.out.println("Student Calculator Application");

        System.out.println("Addition: " + add(20, 20));
        System.out.println("Subtraction: " + subtract(30, 10));
        System.out.println("Multiplication: " + multiply(5, 4));

        System.out.println("\nExecuting Automated Tests...\n");

        if (add(20, 20) == 40 &&
            subtract(30, 10) == 20 &&
            multiply(5, 4) == 20) {

            System.out.println("All Test Cases Passed!");
        } else {
            System.out.println("Test Cases Failed!");
            System.exit(1);
        }
    }
}
