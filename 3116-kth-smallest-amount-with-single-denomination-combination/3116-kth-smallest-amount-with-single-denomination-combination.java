class Solution {
    public long findKthSmallest(int[] coins, int k) {
        int n = coins.length;
        int totalMasks = 1 << n;
        

        long[] lcms = new long[totalMasks];
        int[] signs = new int[totalMasks];
        int minCoin = Integer.MAX_VALUE;
        
        for (int coin : coins) {
            minCoin = Math.min(minCoin, coin);
        }
        
        for (int mask = 1; mask < totalMasks; mask++) {
            long currentLcm = 1;
            int bits = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    currentLcm = lcm(currentLcm, coins[i]);
                    bits++;
                }
            }
            lcms[mask] = currentLcm;
            signs[mask] = (bits % 2 == 1) ? 1 : -1;
        }
        

        long low = 1;
        long high = (long) minCoin * k;
        
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countAmounts(mid, lcms, signs) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        
        return low;
    }
    
    private long countAmounts(long x, long[] lcms, int[] signs) {
        long count = 0;
        for (int mask = 1; mask < lcms.length; mask++) {
            count += signs[mask] * (x / lcms[mask]);
        }
        return count;
    }
    
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

        

