import java.util.Arrays;
import java.util.Scanner;

public class ArrayStatistics {

    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static double calculateAverage(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        return (double) calculateSum(arr) / arr.length;
    }

    public static int findLargest(int[] arr) {
        int largest = arr[0];

        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }
        return largest;
    }

    public static int findSmallest(int[] arr) {
        int smallest = arr[0];

        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }
        return smallest;
    }

    public static int[] sortArray(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        return sorted;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("The list is empty. No calculations possible.");
            sc.close();
            return;
        }

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("\n========== ARRAY STATISTICS ==========");

        System.out.printf("%-20s %10d%n", "Sum:", calculateSum(numbers));
        System.out.printf("%-20s %10.2f%n", "Average:", calculateAverage(numbers));
        System.out.printf("%-20s %10d%n", "Largest:", findLargest(numbers));
        System.out.printf("%-20s %10d%n", "Smallest:", findSmallest(numbers));

        System.out.printf("%-20s %s%n", "Sorted values:",
                Arrays.toString(sortArray(numbers)));

        sc.close();
    }
}