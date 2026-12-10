import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Task5 {

    // 9. Second Largest Distinct Element (without sorting)
    public static int secondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num > second && num != largest) {
                second = num;
            }
        }
        return (second == Integer.MIN_VALUE) ? -1 : second;
    }

    // 10. Second Smallest Distinct Element (without sorting)
    public static int secondSmallest(int[] arr) {
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < smallest) {
                second = smallest;
                smallest = num;
            } else if (num < second && num != smallest) {
                second = num;
            }
        }
        return (second == Integer.MAX_VALUE) ? -1 : second;
    }

    // 11. Left Rotate Array by One
    public static void leftRotateByOne(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
    }

    // 12. Right Rotate Array by One
    public static void rightRotateByOne(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
    }

    // Helper: Reverse subarray from index start to end inclusive
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // 13. Rotate Array to the Left by K Positions (in-place reversal algorithm)
    public static void leftRotateByK(int[] arr, int k) {
        int n = arr.length;
        if (n <= 1) {
            return;
        }
        k = ((k % n) + n) % n;
        if (k == 0) {
            return;
        }
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    // 14. Move Zeros to End (preserving relative order of non-zero elements)
    public static void moveZerosToEnd(int[] arr) {
        int insertPos = 0;

        for (int num : arr) {
            if (num != 0) {
                arr[insertPos++] = num;
            }
        }
        while (insertPos < arr.length) {
            arr[insertPos++] = 0;
        }
    }

    // 15. Remove Duplicates and Print Only Unique Elements
    public static void printUniqueElements(int[] arr) {
        Set<Integer> seen = new LinkedHashSet<>();
        for (int num : arr) {
            seen.add(num);
        }
        for (int unique : seen) {
            System.out.print(unique + " ");
        }
        System.out.println();
    }

    // 16. Frequency of Each Element
    public static void printFrequencies(int[] arr) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println("   " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        int[] base = {10, 5, 20, 20, 8, 15};
        System.out.println("9. Second Largest: " + secondLargest(base));
        System.out.println("10. Second Smallest: " + secondSmallest(base));

        int[] rot1 = {1, 2, 3, 4, 5};
        leftRotateByOne(rot1);
        System.out.println("11. Left Rotate by 1: " + Arrays.toString(rot1));

        int[] rot2 = {1, 2, 3, 4, 5};
        rightRotateByOne(rot2);
        System.out.println("12. Right Rotate by 1: " + Arrays.toString(rot2));

        int[] rotK = {1, 2, 3, 4, 5, 6};
        leftRotateByK(rotK, 2);
        System.out.println("13. Left Rotate by K=2: " + Arrays.toString(rotK));

        int[] zerosArr = {0, 1, 0, 3, 12, 0};
        moveZerosToEnd(zerosArr);
        System.out.println("14. Move Zeros to End: " + Arrays.toString(zerosArr));

        int[] dupArr = {4, 2, 4, 5, 2, 3, 5};
        System.out.print("15. Unique Elements: ");
        printUniqueElements(dupArr);

        System.out.println("16. Element Frequencies:");
        printFrequencies(dupArr);
    }
}