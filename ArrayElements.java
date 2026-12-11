
import java.util.Scanner;

public class ArrayElements {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int size;

        System.out.print("Enter array size: ");
        size = input.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt();
        }

        System.out.println("Array Elements:");

        for (int i = 0; i < size; i++) {
            System.out.println(numbers[i]);
        }

        input.close();
    }
}
