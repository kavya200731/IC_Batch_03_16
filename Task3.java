import java.util.HashMap;
import java.util.HashSet;

public class Task3 {
    // 17. Subarray Sum Equals K (Count)
    public static int subarraySumEqualsK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;
            count += map.getOrDefault(prefixSum - k, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    // 18. Zero Sum Subarray (Exists?)
    public static boolean hasZeroSumSubarray(int[] arr) {
        HashSet<Integer> seenPrefixSums = new HashSet<>();
        int prefixSum = 0;

        for (int num : arr) {
            prefixSum += num;
            if (prefixSum == 0 || seenPrefixSums.contains(prefixSum)) {
                return true;
            }
            seenPrefixSums.add(prefixSum);
        }
        return false;
    }

    // 19. Longest Subarray with Sum K
    public static int longestSubarrayWithSumK(int[] arr, int k) {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (firstIndex.containsKey(prefixSum - k)) {
                int len = i - firstIndex.get(prefixSum - k);
                if (len > maxLen) {
                    maxLen = len;
                }
            }

            if (!firstIndex.containsKey(prefixSum)) {
                firstIndex.put(prefixSum, i);
            }
        }
        return maxLen;
    }

    // 20. Count Zero Sum Subarrays
    public static int countZeroSumSubarrays(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;
            count += map.getOrDefault(prefixSum, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

    // 21. Equal Number of Zeros and Ones (Longest Subarray)
    public static int equalZerosAndOnes(int[] nums) {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int balance = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            balance += (nums[i] == 1) ? 1 : -1;

            if (firstIndex.containsKey(balance)) {
                int len = i - firstIndex.get(balance);
                if (len > maxLen) {
                    maxLen = len;
                }
            } else {
                firstIndex.put(balance, i);
            }
        }
        return maxLen;
    }

    // 22. Count Subarrays with Equal Sum (Target)
    public static int countSubarraysWithEqualSum(int[] arr, int target) {
        return subarraySumEqualsK(arr, target);
    }

    // 23. Subarray Sum Divisible by K
    public static int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> remCount = new HashMap<>();
        remCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;
            int rem = ((prefixSum % k) + k) % k;
            count += remCount.getOrDefault(rem, 0);
            remCount.put(rem, remCount.getOrDefault(rem, 0) + 1);
        }
        return count;
    }

    // 24. Longest Subarray with Equal Zeros and Ones
    public static int longestSubarrayEqualZerosAndOnes(int[] arr) {
        return equalZerosAndOnes(arr);
    }

    // 25. Count Subarrays with Given XOR K
    public static int countSubarraysWithGivenXor(int[] arr, int k) {
        HashMap<Integer, Integer> xorFreq = new HashMap<>();
        xorFreq.put(0, 1);

        int prefixXor = 0;
        int count = 0;

        for (int num : arr) {
            prefixXor ^= num;
            int targetEarlierXor = prefixXor ^ k;
            count += xorFreq.getOrDefault(targetEarlierXor, 0);
            xorFreq.put(prefixXor, xorFreq.getOrDefault(prefixXor, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] sumArr = {1, 1, 1};
        System.out.println("17. Subarray Sum Equals K (k=2): " + subarraySumEqualsK(sumArr, 2));

        int[] zeroArr = {4, 2, -3, 1, 6};
        System.out.println("18. Has Zero Sum Subarray: " + hasZeroSumSubarray(zeroArr));

        int[] longArr = {10, 5, 2, 7, 1, 9};
        System.out.println("19. Longest Subarray with Sum K (k=15): " + longestSubarrayWithSumK(longArr, 15));

        int[] zeroCountArr = {0, 0, 5, 5, 0, 0};
        System.out.println("20. Count Zero Sum Subarrays: " + countZeroSumSubarrays(zeroCountArr));

        int[] binArr = {0, 1, 1, 0, 1, 1, 1, 0};
        System.out.println("21. Equal Zeros and Ones Max Length: " + equalZerosAndOnes(binArr));

        int[] targetArr = {3, 4, 7, 2, -3, 1, 4, 2};
        System.out.println("22. Count Subarrays with Target Sum (target=7): " + countSubarraysWithEqualSum(targetArr, 7));

        int[] divArr = {4, 5, 0, -2, -3, 1};
        System.out.println("23. Subarray Sum Divisible by K (k=5): " + subarraysDivByK(divArr, 5));

        System.out.println("24. Longest Subarray Equal Zeros and Ones: " + longestSubarrayEqualZerosAndOnes(binArr));

        int[] xorArr = {4, 2, 2, 6, 4};
        System.out.println("25. Count Subarrays with Given XOR (k=6): " + countSubarraysWithGivenXor(xorArr, 6));
    }
}

