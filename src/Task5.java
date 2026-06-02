import java.util.Random;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the array size: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(100) - 20; // від -20 до 79
        }

        System.out.println("Generated array:");
        printArray(arr);

        System.out.print("Check for (1) increase or (2) decrease? ");
        int choice = scanner.nextInt();

        boolean isSorted = false;

        if (choice == 1) {
            isSorted = isIncreasing(arr);
            System.out.println(isSorted ? "The array is growing." : "The array is NOT growing.");
        } else if (choice == 2) {
            isSorted = isDecreasing(arr);
            System.out.println(isSorted ? "The array is decreasing." : "The array is NOT decreasing.");
        } else {
            System.out.println("Wrong choice!");
        }
    }

    public static boolean isIncreasing(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) return false;
        }
        return true;
    }

    public static boolean isDecreasing(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) return false;
        }
        return true;
    }

    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }
}