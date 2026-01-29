import java.util.Arrays;

public class AlgorithmVisualiser {

    // Bubble Sort with visualisation
    public static void bubbleSortVisual(int[] arr) {
        int n = arr.length;
        System.out.println("Starting Bubble Sort...\n");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.println("Comparing " + arr[j] + " and " + arr[j + 1]);

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    System.out.println(" Swapped -> " + Arrays.toString(arr));
                } else {
                    System.out.println(" No swap -> " + Arrays.toString(arr));
                }
            }
            System.out.println("End of pass " + (i + 1) + ": " + Arrays.toString(arr) + "\n");
        }

        System.out.println("Bubble Sort Completed!\n");
    }

    // Binary Search with visualisation
    public static int binarySearchVisual(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        System.out.println("Starting Binary Search...\n");

        while (low <= high) {
            int mid = (low + high) / 2;
            System.out.println("Checking middle value: " + arr[mid]);

            if (arr[mid] == target) {
                System.out.println("Target " + target + " found at index " + mid);
                return mid;
            } else if (arr[mid] < target) {
                System.out.println("Target is greater, moving right\n");
                low = mid + 1;
            } else {
                System.out.println("Target is smaller, moving left\n");
                high = mid - 1;
            }
        }

        System.out.println("Target not found");
        return -1;
    }

    // Main method
    public static void main(String[] args) {
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Original array: " + Arrays.toString(numbers) + "\n");

        bubbleSortVisual(numbers);
        binarySearchVisual(numbers, 25);
    }
}