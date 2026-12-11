import java.util.Scanner;

public class ArrayAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Array size must be positive.");
            input.close();
            return;
        }
        int[] numbers = new int[size];
        double sum = 0;
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt();
            sum += numbers[i];
        }
        double average = sum / size;
        System.out.printf("Average = %.2f%n", average);
        input.close();
    }
}
