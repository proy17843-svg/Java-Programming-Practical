import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        int search, i;
        boolean found = false;
        System.out.println("Enter 5 numbers:");
        for (i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter number to search: ");
        search = sc.nextInt();
        for (i = 0; i < 5; i++) {
            if (arr[i] == search) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Number found at position " + (i + 1));
        } else {
            System.out.println("Number not found.");
        }

        sc.close();
    }
}
