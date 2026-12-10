import java.util.Arrays;

public class Task4 {

    // 1. Array Traversal: Print all elements one by one
    public static void printElements(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // 2. Sum of Array Elements
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // 3. Average of Array Elements
    public static double averageArray(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }
        return (double) sumArray(arr) / arr.length;
    }

    // 4. Maximum Element (without built-in methods)
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 5. Minimum Element (without built-in methods)
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // 6. Count Even and Odd Elements (returns int[]{evenCount, oddCount})
    public static int[] countEvenOdd(int[] arr) {
        int evenCount = 0;
        int oddCount = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        return new int[]{evenCount, oddCount};
    }

    // 7. Search an Element (target K)
    public static boolean searchElement(int[] arr, int k) {
        for (int num : arr) {
            if (num == k) {
                return true;
            }
        }
        return false;
    }

    // 8. Reverse an Array in-place (without using another array)
    public static void reverseInPlace(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 7, 25, 4, 18, 9};

        // 1. Array Traversal
        System.out.print("1. Array Elements: ");
        printElements(arr);

        // 2. Sum of Array Elements
        int sum = sumArray(arr);
        System.out.println("2. Sum: " + sum);

        // 3. Average of Array Elements
        System.out.println("3. Average: " + averageArray(arr));

        // 4. Maximum Element
        System.out.println("4. Maximum Element: " + findMax(arr));

        // 5. Minimum Element
        System.out.println("5. Minimum Element: " + findMin(arr));

        // 6. Count Even and Odd Elements
        int[] counts = countEvenOdd(arr);
        System.out.println("6. Even Count: " + counts[0] + ", Odd Count: " + counts[1]);

        // 7. Search an Element
        int target = 25;
        System.out.println("7. Contains " + target + ": " + searchElement(arr, target));

        // 8. Reverse an Array
        reverseInPlace(arr);
        System.out.println("8. Reversed Array: " + Arrays.toString(arr));
    }
}