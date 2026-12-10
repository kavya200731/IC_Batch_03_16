import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Task6 {

    // 17. Find Missing Number in 1..N (array has N - 1 elements)
    public static int findMissingNumber(int[] arr, int n) {
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        return (int) (expectedSum - actualSum);
    }

    // 18. Find Duplicate Elements (preserving order of first duplicate occurrence)
    public static List<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new LinkedHashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        return new ArrayList<>(duplicates);
    }

    // 19. Leaders in an Array (elements strictly greater than all elements to their right)
    public static List<Integer> findLeaders(int[] arr) {
        List<Integer> leadersFromRight = new ArrayList<>();
        if (arr.length == 0) {
            return leadersFromRight;
        }

        int maxFromRight = arr[arr.length - 1];
        leadersFromRight.add(maxFromRight);

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > maxFromRight) {
                maxFromRight = arr[i];
                leadersFromRight.add(arr[i]);
            }
        }

        List<Integer> leadersLeftToRight = new ArrayList<>(leadersFromRight.size());
        for (int i = leadersFromRight.size() - 1; i >= 0; i--) {
            leadersLeftToRight.add(leadersFromRight.get(i));
        }
        return leadersLeftToRight;
    }

    // 20. Majority Element (> N/2 times) using Boyer-Moore Voting Algorithm
    public static int majorityElement(int[] arr) {
        int candidate = 0;
        int count = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int occurrences = 0;
        for (int num : arr) {
            if (num == candidate) {
                occurrences++;
            }
        }
        return (occurrences > arr.length / 2) ? candidate : -1;
    }

    // 21. Maximum Difference arr[j] - arr[i] such that j > i
    public static int maxDifference(int[] arr) {
        if (arr.length < 2) {
            return 0;
        }
        int minSoFar = arr[0];
        int maxDiff = Integer.MIN_VALUE;

        for (int j = 1; j < arr.length; j++) {
            maxDiff = Math.max(maxDiff, arr[j] - minSoFar);
            if (arr[j] < minSoFar) {
                minSoFar = arr[j];
            }
        }
        return maxDiff;
    }

    // 22. Maximum Subarray Sum (Kadane's Algorithm)
    public static int maxSubarraySum(int[] arr) {
        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    // 23. Two Sum Problem: returns indices {idx1, idx2} whose values sum to target K, or {-1, -1}
    public static int[] twoSum(int[] arr, int k) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = k - arr[i];
            if (indexMap.containsKey(complement)) {
                return new int[]{indexMap.get(complement), i};
            }
            indexMap.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    // 24. Sort an Array of 0s, 1s, and 2s (Dutch National Flag Algorithm)
    public static void sort012(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    // 25. Merge Two Sorted Arrays into a Single Sorted Array
    public static int[] mergeSortedArrays(int[] a, int[] b) {
        int[] merged = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                merged[k++] = a[i++];
            } else {
                merged[k++] = b[j++];
            }
        }
        while (i < a.length) {
            merged[k++] = a[i++];
        }
        while (j < b.length) {
            merged[k++] = b[j++];
        }
        return merged;
    }

    public static void main(String[] args) {
        int[] missingArr = {1, 2, 4, 5, 6};
        System.out.println("17. Missing Number (N=6): " + findMissingNumber(missingArr, 6));

        int[] dupArr = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("18. Duplicate Elements: " + findDuplicates(dupArr));

        int[] leaderArr = {16, 17, 4, 3, 5, 2};
        System.out.println("19. Leaders in Array: " + findLeaders(leaderArr));

        int[] majArr = {2, 2, 1, 1, 1, 2, 2};
        System.out.println("20. Majority Element: " + majorityElement(majArr));

        int[] diffArr = {2, 3, 10, 6, 4, 8, 1};
        System.out.println("21. Maximum Difference (j > i): " + maxDifference(diffArr));

        int[] kadaneArr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("22. Maximum Subarray Sum: " + maxSubarraySum(kadaneArr));

        int[] twoSumArr = {2, 7, 11, 15};
        System.out.println("23. Two Sum Indices (K=9): " + Arrays.toString(twoSum(twoSumArr, 9)));

        int[] colors = {2, 0, 2, 1, 1, 0};
        sort012(colors);
        System.out.println("24. Sorted 0s, 1s, 2s: " + Arrays.toString(colors));

        int[] s1 = {1, 3, 5};
        int[] s2 = {2, 4, 6, 8};
        System.out.println("25. Merged Sorted Arrays: " + Arrays.toString(mergeSortedArrays(s1, s2)));
    }
}