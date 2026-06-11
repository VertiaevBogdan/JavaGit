package calculator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

interface Calculator {
    int add(int a, int b);
    int subtract(int a, int b);
    int multiply(int a, int b);
    int divide(int a, int b);
    int power(int a, int b);
    int modulo(int a, int b);
}

@FunctionalInterface
interface DoubleOperation{
    double apply(int a, int b);
}

public class BasicCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b){
        return a - b;
    }

    @Override
    public int multiply(int a, int b){
        return a * b;
    }

    @Override
    public int divide(int a, int b){
        if (b == 0){
            throw new ArithmeticException("Ты ебанутый?");
        }
        return a / b;
    }

    @Override
    public int power(int a, int b){
        int num;
        for (num = 1 ; b > 0; b--) {
            num = num * a;
        }

        return num;
    }

    @Override
    public int modulo(int a, int b){
        return a % b;
    }

    public static void main(String[] args) {
        int firstNum, secondNum;
        String operation;

        if (args.length < 3){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Usage: FirstArg SecondArg Operation");
            System.out.println("Operations: add, subtract, multiply, divide, power, modulo");
            System.out.println("Input an operation: ");
            operation = scanner.next().toLowerCase();
            System.out.println("Input first number: ");
            firstNum = scanner.nextInt();
            System.out.println("Input second number: ");
            secondNum = scanner.nextInt();
        } else {
            // parsing

            operation = args[0].toLowerCase();

            try {
                firstNum = Integer.parseInt(args[1]);
                secondNum = Integer.parseInt(args[2]);
            } catch (NumberFormatException e){
                System.out.println("Error: wrong numbers");
                return;
            }
        }



        final BasicCalculator calc = new BasicCalculator();

        Map<String, DoubleOperation> operations = new HashMap<>();
        operations.put("add", calc::add);
        operations.put("subtract", calc::subtract);
        operations.put("multiply", calc::multiply);
        operations.put("divide", calc::divide);
        operations.put("power", calc::power);
        operations.put("modulo", calc::modulo);

        if (!operations.containsKey(operation)){
            System.out.println("Operation not found");
            return;
        }

        try {
            double result = operations.get(operation).apply(firstNum, secondNum);
            System.out.printf("%d %s %d = %.2f%n", firstNum, getOperationSymbol(operation), secondNum, result);
        } catch (ArithmeticException e){
            System.out.println("Error during calculation");
            return;
        }
    }

    private static String getOperationSymbol(String op) {
        return switch (op) {
            case "add" -> "+";
            case "subtract" -> "-";
            case "multiply" -> "*";
            case "divide" -> "/";
            case "power" -> "^";
            case "modulo" -> "%";
            default -> throw new IllegalStateException("Unexpected value: " + op);
        };
    }

}

