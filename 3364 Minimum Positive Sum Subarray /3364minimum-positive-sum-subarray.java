import java.util.*;

class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {

        int n = nums.size();
        int minSum = Integer.MAX_VALUE;

        // Try every possible subarray length
        for (int len = l; len <= r; len++) {

            int sum = 0;

            // Calculate the sum of the first window
            for (int i = 0; i < len; i++) {
                sum += nums.get(i);
            }

            // Check first window
            if (sum > 0) {
                minSum = Math.min(minSum, sum);
            }

            // Slide the window
            for (int i = len; i < n; i++) {

                // Add new element
                sum += nums.get(i);

                // Remove element leaving the window
                sum -= nums.get(i - len);

                // Update minimum positive sum
                if (sum > 0) {
                    minSum = Math.min(minSum, sum);
                }
            }
        }

        // No positive subarray found
        return minSum == Integer.MAX_VALUE ? -1 : minSum;
    }
}