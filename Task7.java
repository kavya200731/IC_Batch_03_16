import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task7 {

    // 1. Print Array in Alternate Order: even indices first, then odd indices
    public static void printAlternateOrder(int[] arr) {
        for (int i = 0; i < arr.length; i += 2) {
            System.out.print(arr[i] + " ");
        }
        for (int i = 1; i < arr.length; i += 2) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 2. Swap First and Last Elements
    public static void swapFirstAndLast(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        int temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;
    }

    // 3. Count Positive, Negative and Zero Elements -> {positive, negative, zero}
    public static int[] countPosNegZero(int[] arr) {
        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int num : arr) {
            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            } else {
                zero++;
            }
        }
        return new int[]{positive, negative, zero};
    }

    // 4. Find All Indices of Target K
    public static List<Integer> findAllIndices(int[] arr, int k) {
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                indices.add(i);
            }
        }
        return indices;
    }

    // 5. Check Sorted Array in Ascending Order (non-decreasing)
    public static boolean isSortedAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    // 6. Copy Array Elements (without built-in copy methods)
    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }

    // 7. Replace Negative Elements with Zero
    public static void replaceNegativesWithZero(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                arr[i] = 0;
            }
        }
    }

    // 8. Difference Between Maximum and Minimum Elements
    public static int maxMinDifference(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return max - min;
    }

    public static void main(String[] args) {
        int[] sample = {10, 20, 30, 40, 50, 60};
        System.out.print("1. Alternate Order (Even indices then Odd): ");
        printAlternateOrder(sample);

        int[] swapArr = {5, 12, 8, 21};
        swapFirstAndLast(swapArr);
        System.out.println("2. Swap First & Last: " + Arrays.toString(swapArr));

        int[] mixed = {4, -2, 0, 7, -9, 0, 3};
        int[] counts = countPosNegZero(mixed);
        System.out.println("3. Positive: " + counts[0] + ", Negative: " + counts[1] + ", Zero: " + counts[2]);

        int[] searchArr = {2, 5, 2, 8, 2, 9};
        System.out.println("4. All Indices of 2: " + findAllIndices(searchArr, 2));

        int[] sortedArr = {1, 3, 5, 5, 9};
        System.out.println("5. Is Sorted Ascending: " + isSortedAscending(sortedArr));

        int[] copied = copyArray(sortedArr);
        System.out.println("6. Copied Array: " + Arrays.toString(copied));

        int[] negArr = {6, -4, 3, -1, 0, -7};
        replaceNegativesWithZero(negArr);
        System.out.println("7. After Replacing Negatives with 0: " + Arrays.toString(negArr));

        int[] diffArr = {14, 3, 25, 9, 1};
        System.out.println("8. Max - Min Difference: " + maxMinDifference(diffArr));
    }
}