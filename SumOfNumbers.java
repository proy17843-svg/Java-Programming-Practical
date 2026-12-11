import java.util.Scanner;

public class SumOfNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number, sum = 0;

        System.out.print("Enter a number: ");
        number = input.nextInt();

        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }

        System.out.println("Sum of Numbers = " + sum);

        input.close();
    }
}
