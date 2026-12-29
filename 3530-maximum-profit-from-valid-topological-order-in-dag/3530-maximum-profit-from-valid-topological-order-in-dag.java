class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereq[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        java.util.Arrays.fill(dp, Integer.MIN_VALUE / 4);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int cur = dp[mask];
            if (cur < 0) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & mask) != prereq[v]) continue;

                int nextMask = mask | (1 << v);
                int candidate = cur + score[v] * pos;
                if (candidate > dp[nextMask]) {
                    dp[nextMask] = candidate;
                }
            }
        }

        return dp[fullMask - 1];
    }
}

        

