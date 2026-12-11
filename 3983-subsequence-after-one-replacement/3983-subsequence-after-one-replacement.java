class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // leftMatch[i]: earliest index in t where s[i - 1] can be matched (for i > 0)
        int[] leftMatch = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            leftMatch[i] = (i == 0) ? -1 : (tPtr > 0 ? tPtr - 1 : m);
            if (i > 0 && leftMatch[i] == -1) {
                // s[0..i-1] couldn't even match s[0]
                leftMatch[i] = m;
            }
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                if (i > 0) {
                    leftMatch[i] = tPtr - 1;
                    // Recompute exact last matched index for s[0..i-1]
                }
                tPtr++;
            } else {
                tPtr = m + 1; // Mark remaining prefixes as impossible
            }
        }

        // Cleaner two-pass prefix & suffix construction:
        int[] prefixEnd = new int[n]; // prefixEnd[i] = last index in t used by s[0..i-1]
        prefixEnd[0] = -1;
        int p = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                prefixEnd[i] = (p > 0) ? p - 1 : m;
                if (i == 1 && prefixEnd[1] == 0 && t.charAt(0) != s.charAt(0)) {
                    prefixEnd[1] = m;
                }
            }
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                p++;
            } else {
                p = m + 1;
            }
        }

        // If s[0..n-1] matched completely, p <= m after the loop
        if (p <= m) {
            return true;
        }

        // suffixStart[i] = first index in t used by s[i+1..n-1]
        int[] suffixStart = new int[n];
        suffixStart[n - 1] = m;
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1) {
                suffixStart[i] = (q < m - 1) ? q + 1 : -1;
            }
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                q--;
            } else {
                q = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = prefixEnd[i];
            int right = suffixStart[i];
            if (left != m && right != -1 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}

        

