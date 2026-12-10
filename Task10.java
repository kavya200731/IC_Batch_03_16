import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Task10 {

    // 17. Longest Consecutive Sequence
    public static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int best = 0;
        for (int num : numSet) {
            // Start counting only when num is the beginning of a sequence
            if (!numSet.contains(num - 1)) {
                int current = num;
                int streak = 1;

                while (numSet.contains(current + 1)) {
                    current++;
                    streak++;
                }
                if (streak > best) {
                    best = streak;
                }
            }
        }
        return best;
    }

    // 18. Subarray with Given Sum (non-negative integers) -> returns {startIdx, endIdx} or {-1, -1}
    public static int[] subarrayWithGivenSum(int[] arr, int k) {
        int left = 0;
        long currentSum = 0;

        for (int right = 0; right < arr.length; right++) {
            currentSum += arr[right];

            while (currentSum > k && left <= right) {
                currentSum -= arr[left];
                left++;
            }

            if (currentSum == k) {
                return new int[]{left, right};
            }
        }
        return new int[]{-1, -1};
    }

    // 19. Maximum Product Subarray
    public static int maxProductSubarray(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            if (curr < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(curr, maxProd * curr);
            minProd = Math.min(curr, minProd * curr);
            result = Math.max(result, maxProd);
        }
        return result;
    }

    // 20. Trapping Rain Water (two-pointer approach)
    public static int trapRainWater(int[] height) {
        if (height.length < 3) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int trapped = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    trapped += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    trapped += rightMax - height[right];
                }
                right--;
            }
        }
        return trapped;
    }

    // 21. Best Time to Buy and Sell Stock (single transaction)
    public static int maxProfit(int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int minPrice = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else if (prices[i] - minPrice > profit) {
                profit = prices[i] - minPrice;
            }
        }
        return profit;
    }

    // 22. First Repeating Element (smallest first occurrence index; returns -1 if none)
    public static int firstRepeatingElement(int[] arr) {
        Set<Integer> repeatedCandidates = new HashSet<>();
        Set<Integer> seenOnce = new HashSet<>();

        // Scan right-to-left so the earliest index in the array wins
        for (int i = arr.length - 1; i >= 0; i--) {
            if (seenOnce.contains(arr[i])) {
                repeatedCandidates.add(arr[i]);
            } else {
                seenOnce.add(arr[i]);
            }
        }

        for (int num : arr) {
            if (repeatedCandidates.contains(num)) {
                return num;
            }
        }
        return -1;
    }

    // 23. First Non-Repeating Element (returns -1 if none)
    public static int firstNonRepeatingElement(int[] arr) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return -1;
    }

    // 24. Next Greater Element to the Right (monotonic stack)
    public static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] nge = new int[n];
        Arrays.fill(nge, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
                int idx = stack.pop();
                nge[idx] = arr[i];
            }
            stack.push(i);
        }
        return nge;
    }

    // 25. Rearrange Array by Index: place arr[i] at target position indexArr[i]
    public static int[] rearrangeByIndex(int[] arr, int[] indexArr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[indexArr[i]] = arr[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] consecArr = {100, 4, 200, 1, 3, 2};
        System.out.println("17. Longest Consecutive Sequence: " + longestConsecutive(consecArr));

        int[] subArr = {1, 4, 20, 3, 10, 5};
        System.out.println("18. Subarray Indices for Sum K=33: " + Arrays.toString(subarrayWithGivenSum(subArr, 33)));

        int[] prodArr = {2, 3, -2, 4};
        System.out.println("19. Maximum Product Subarray: " + maxProductSubarray(prodArr));

        int[] bars = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("20. Trapped Rain Water: " + trapRainWater(bars));

        int[] stockPrices = {7, 1, 5, 3, 6, 4};
        System.out.println("21. Best Time to Buy & Sell Stock Profit: " + maxProfit(stockPrices));

        int[] repArr = {10, 5, 3, 4, 3, 5, 6};
        System.out.println("22. First Repeating Element: " + firstRepeatingElement(repArr));

        int[] nonRepArr = {9, 4, 9, 6, 7, 4};
        System.out.println("23. First Non-Repeating Element: " + firstNonRepeatingElement(nonRepArr));

        int[] ngeArr = {4, 5, 2, 25};
        System.out.println("24. Next Greater Elements: " + Arrays.toString(nextGreaterElements(ngeArr)));

        int[] values = {50, 40, 70, 60, 90};
        int[] targetIndices = {3, 0, 4, 1, 2};
        System.out.println("25. Rearranged Array by Index: " + Arrays.toString(rearrangeByIndex(values, targetIndices)));
    }
}