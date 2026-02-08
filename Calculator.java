class CalcLogic { 
    public int add(int a, int b) { 
        return a + b; 
    }

    public int multiply(int a, int b) { 
        return a * b; 
    }

    public int square(int a) { 
        return a * a; 
    }
}

public class Calculator { 
    public static void main(String[] args) {

        CalcLogic calc = new CalcLogic();

        // Expression 1: (3 * 4 + 5 * 7)^2
        int res1 = calc.square(calc.add(calc.multiply(3, 4), calc.multiply(5, 7)));

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int res2 = calc.add(
                calc.square(calc.add(4, 7)), 
                calc.square(calc.add(8, 3))
        );

        System.out.println("Result 1: " + res1);
        System.out.println("Result 2: " + res2);
    }
}
