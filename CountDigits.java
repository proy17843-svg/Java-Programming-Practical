import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number, count = 0;
        System.out.print("Enter a number: ");
        number = input.nextInt();
        number = Math.abs(number);
        if (number == 0) {
            count = 1;
        } else {
            while (number > 0) {
                number = number / 10;
                count++;
            }
        }
        System.out.println("Total Digits = " + count);

        input.close();
    }
}
