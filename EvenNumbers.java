import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;
        System.out.print("Enter the limit: ");
        number = input.nextInt();
        System.out.println("Even Numbers from 1 to " + number + ":");
        for (int i = 2; i <= number; i += 2) {
            System.out.print(i + " ");
        }
        input.close();
    }
}
