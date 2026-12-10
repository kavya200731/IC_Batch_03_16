import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Task8 {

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

    // 9. Left Rotate Array by K Positions (Reversal Technique)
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

    // 10. Right Rotate Array by K Positions (Reversal Technique)
    public static void rightRotateByK(int[] arr, int k) {
        int n = arr.length;
        if (n <= 1) {
            return;
        }
        k = ((k % n) + n) % n;
        if (k == 0) {
            return;
        }
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    // 11. Find Common Elements Present in Both Arrays (distinct common elements)
    public static List<Integer> findCommonElements(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        for (int num : a) {
            setA.add(num);
        }
        Set<Integer> common = new LinkedHashSet<>();
        for (int num : b) {
            if (setA.contains(num)) {
                common.add(num);
            }
        }
        return new ArrayList<>(common);
    }

    // 12. Find Union of Two Arrays (all distinct elements from both)
    public static int[] unionOfArrays(int[] a, int[] b) {
        Set<Integer> unionSet = new LinkedHashSet<>();
        for (int num : a) {
            unionSet.add(num);
        }
        for (int num : b) {
            unionSet.add(num);
        }

        int[] result = new int[unionSet.size()];
        int idx = 0;
        for (int num : unionSet) {
            result[idx++] = num;
        }
        return result;
    }

    // 13. Find Intersection of Two Arrays (common distinct elements)
    public static int[] intersectionOfArrays(int[] a, int[] b) {
        Set<Integer> setA = new HashSet<>();
        for (int num : a) {
            setA.add(num);
        }
        Set<Integer> interSet = new LinkedHashSet<>();
        for (int num : b) {
            if (setA.contains(num)) {
                interSet.add(num);
            }
        }

        int[] result = new int[interSet.size()];
        int idx = 0;
        for (int num : interSet) {
            result[idx++] = num;
        }
        return result;
    }

    // 14. Pair with Minimum Absolute Difference -> returns int[]{elem1, elem2}
    public static int[] pairWithMinDifference(int[] arr) {
        if (arr.length < 2) {
            return new int[]{};
        }
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);

        int minDiff = Integer.MAX_VALUE;
        int[] bestPair = new int[]{sorted[0], sorted[1]};

        for (int i = 1; i < sorted.length; i++) {
            int diff = Math.abs(sorted[i] - sorted[i - 1]);
            if (diff < minDiff) {
                minDiff = diff;
                bestPair[0] = sorted[i - 1];
                bestPair[1] = sorted[i];
            }
        }
        return bestPair;
    }

    // 15. Check Array Equality (same elements in the same order)
    public static boolean areArraysEqual(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    // 16. Rearrange Positive and Negative Numbers Alternately (wherever possible)
    public static int[] rearrangeAlternatingPosNeg(int[] arr) {
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        for (int num : arr) {
            if (num >= 0) {
                pos.add(num);
            } else {
                neg.add(num);
            }
        }

        int[] res = new int[arr.length];
        int i = 0, p = 0, q = 0;

        while (p < pos.size() && q < neg.size()) {
            res[i++] = pos.get(p++);
            res[i++] = neg.get(q++);
        }
        while (p < pos.size()) {
            res[i++] = pos.get(p++);
        }
        while (q < neg.size()) {
            res[i++] = neg.get(q++);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] leftArr = {1, 2, 3, 4, 5, 6};
        leftRotateByK(leftArr, 2);
        System.out.println("9. Left Rotate by K=2: " + Arrays.toString(leftArr));

        int[] rightArr = {1, 2, 3, 4, 5, 6};
        rightRotateByK(rightArr, 2);
        System.out.println("10. Right Rotate by K=2: " + Arrays.toString(rightArr));

        int[] a = {1, 2, 4, 5, 2};
        int[] b = {2, 3, 5, 6, 5};
        System.out.println("11. Common Elements: " + findCommonElements(a, b));
        System.out.println("12. Union of Arrays: " + Arrays.toString(unionOfArrays(a, b)));
        System.out.println("13. Intersection of Arrays: " + Arrays.toString(intersectionOfArrays(a, b)));

        int[] diffArr = {4, 9, 1, 32, 13, 3};
        System.out.println("14. Pair with Min Difference: " + Arrays.toString(pairWithMinDifference(diffArr)));

        int[] eq1 = {10, 20, 30};
        int[] eq2 = {10, 20, 30};
        System.out.println("15. Arrays Equal: " + areArraysEqual(eq1, eq2));

        int[] altArr = {1, -2, 3, -4, -5, 6, 7};
        System.out.println("16. Alternating Pos/Neg: " + Arrays.toString(rearrangeAlternatingPosNeg(altArr)));
    }
}