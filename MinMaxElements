import java.util.Scanner;

public class MinMaxElements {

    // a) Method to calculate minimum
    public static int findMin(int[] array) {
        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        return min;
    }

    // b) Method to calculate maximum
    public static int findMax(int[] array) {
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        return max;
    }

    // c) Method to calculate both min and max at the same time
    public static int[] findMinAndMax(int[] array) {
        int min = array[0];
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        return new int[]{min, max};
    }

    public static void main(String[] args) {

        // i) Take array from command line arguments
        if (args.length > 0) {
            int[] commandLineArray = new int[args.length];

            for (int i = 0; i < args.length; i++) {
                commandLineArray[i] = Integer.parseInt(args[i]);
            }

            System.out.println("From Command Line:");
            System.out.println("Minimum: " + findMin(commandLineArray));
            System.out.println("Maximum: " + findMax(commandLineArray));

            int[] result = findMinAndMax(commandLineArray);
            System.out.println("Both (Min, Max): " + result[0] + ", " + result[1]);
        }

        // ii) Take array using Scanner
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter number of elements: ");
        int n = scanner.nextInt();

        int[] userArray = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            userArray[i] = scanner.nextInt();
        }

        System.out.println("\nFrom Scanner Input:");
        System.out.println("Minimum: " + findMin(userArray));
        System.out.println("Maximum: " + findMax(userArray));

        int[] result2 = findMinAndMax(userArray);
        System.out.println("Both (Min, Max): " + result2[0] + ", " + result2[1]);

        scanner.close();
    }
}