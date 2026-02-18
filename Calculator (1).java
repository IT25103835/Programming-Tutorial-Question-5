package Q05;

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
        Calculator calculator = new Calculator();


        int result1 = calculator.multiply(3, 4) + calculator.multiply(5, 7);
        int squaredResult1 = calculator.square(result1);


        int result2 = calculator.add(4, 7);
        int result3 = calculator.add(8, 3);
        int squaredResult2 = calculator.square(result2);
        int squaredResult3 = calculator.square(result3);

        int finalResult2 = squaredResult2 + squaredResult3;


        System.out.println("Result of (3 * 4 + 5 * 7)^2: " + squaredResult1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2: " + finalResult2);
    }
}
