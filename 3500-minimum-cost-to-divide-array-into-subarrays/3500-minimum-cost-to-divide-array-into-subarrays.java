class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n];
        long[] prefCost = new long[n];
        for (int i = 0; i < n; i++) {
            prefNums[i] = nums[i] + (i > 0 ? prefNums[i - 1] : 0);
            prefCost[i] = cost[i] + (i > 0 ? prefCost[i - 1] : 0);
        }

        long totalCost = prefCost[n - 1];
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long prevCost = (i > 0) ? prefCost[i - 1] : 0;
            long best = Long.MAX_VALUE;

            for (int j = i + 1; j <= n; j++) {
                long subCost = prefCost[j - 1] - prevCost;
                long cur = (prefNums[j - 1] + k) * subCost
                         + k * (totalCost - prefCost[j - 1])
                         + dp[j];
                if (cur < best) {
                    best = cur;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}

        

