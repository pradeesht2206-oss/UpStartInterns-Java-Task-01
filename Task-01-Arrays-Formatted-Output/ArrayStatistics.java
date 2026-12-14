
import java.util.Scanner;
import java.util.Arrays;

public class ArrayStatistics {

    public static int calculateSum(int[] numbers) {
        int sum = 0;

        for (int num : numbers) {
            sum += num;
        }

        return sum;
    }

    public static double calculateAverage(int[] numbers) {
        return (double) calculateSum(numbers) / numbers.length;
    }

    public static int findLargest(int[] numbers) {
        int largest = numbers[0];

        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }

        return largest;
    }

    public static int findSmallest(int[] numbers) {
        int smallest = numbers[0];

        for (int num : numbers) {
            if (num < smallest) {
                smallest = num;
            }
        }

        return smallest;
    }

    public static void sortArray(int[] numbers) {
        Arrays.sort(numbers);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid number of elements.");
        } 
        else if (n == 0) {
            System.out.println("The list is empty.");
        } 
        else {

            int[] numbers = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = sc.nextInt();
            }

            System.out.println("\n========== ARRAY STATISTICS ==========");

            System.out.printf("%-20s : %d%n",
                    "Sum", calculateSum(numbers));

            System.out.printf("%-20s : %.2f%n",
                    "Average", calculateAverage(numbers));

            System.out.printf("%-20s : %d%n",
                    "Largest", findLargest(numbers));

            System.out.printf("%-20s : %d%n",
                    "Smallest", findSmallest(numbers));

            sortArray(numbers);

            System.out.printf("%-20s : %s%n",
                    "Sorted Values", Arrays.toString(numbers));

            System.out.println("======================================");
        }

        sc.close();
    }
}
