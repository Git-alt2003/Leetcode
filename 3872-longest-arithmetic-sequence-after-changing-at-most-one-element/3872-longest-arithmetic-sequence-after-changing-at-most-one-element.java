class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }



        int[] L = new int[n];
        long[] dL = new long[n];
        L[0] = 1;
        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (i >= 2 && L[i - 1] >= 2 && diff == dL[i - 1]) {
                L[i] = L[i - 1] + 1;
                dL[i] = dL[i - 1];
            } else {
                L[i] = 2;
                dL[i] = diff;
            }
        }



        int[] R = new int[n];
        long[] dR = new long[n];
        R[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (i + 2 < n && R[i + 1] >= 2 && diff == dR[i + 1]) {
                R[i] = R[i + 1] + 1;
                dR[i] = dR[i + 1];
            } else {
                R[i] = 2;
                dR[i] = diff;
            }
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, L[i]);
            ans = Math.max(ans, R[i]);
        }


        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                long gap = (long) nums[i + 1] - nums[i - 1];
                boolean leftHasStep = L[i - 1] >= 2;
                boolean rightHasStep = R[i + 1] >= 2;

                if (leftHasStep && rightHasStep && dL[i - 1] == dR[i + 1] && gap == 2L * dL[i - 1]) {
                    ans = Math.max(ans, L[i - 1] + R[i + 1] + 1);
                }
                if (leftHasStep && gap == 2L * dL[i - 1]) {
                    ans = Math.max(ans, L[i - 1] + 2);
                }
                if (rightHasStep && gap == 2L * dR[i + 1]) {
                    ans = Math.max(ans, R[i + 1] + 2);
                }
            }
        }

        return ans;
    }
}

        

