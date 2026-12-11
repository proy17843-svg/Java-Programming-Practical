import java.util.Scanner;

class MathOperations {
    int add(int a, int b) {
        return a + b;
    }
    int multiply(int a, int b) {
        return a * b;
    }
}

class StringOperations {
    String convertUpper(String text) {
        return text.toUpperCase();
    }

    int getLength(String text) {
        return text.length();
    }
}

public class MathStringPackages {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MathOperations math = new MathOperations();
        StringOperations str = new StringOperations();
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        System.out.println("Addition: " + math.add(a, b));
        System.out.println("Multiplication: " + math.multiply(a, b));
        input.nextLine();
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        System.out.println("Uppercase: " + str.convertUpper(text));
        System.out.println("Length: " + str.getLength(text));
        input.close();
    }
}
