class Solution {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int oddCount = 0;
        char midChar = 0;
        for (int c = 0; c < 26; c++) {
            if (freq[c] % 2 != 0) {
                oddCount++;
                midChar = (char) ('a' + c);
                freq[c]--;
            }
        }

        if (oddCount > 1 || (n % 2 == 0 && oddCount == 1)) {
            return "";
        }

        int halfLen = n / 2;
        int[] halfCount = new int[26];
        for (int c = 0; c < 26; c++) {
            halfCount[c] = freq[c] / 2;
        }

        char[] left = new char[halfLen];
        return dfs(0, halfLen, left, halfCount, target, midChar, n % 2 == 1);
    }

    private String dfs(int i, int halfLen, char[] left, int[] halfCount,
                       String target, char midChar, boolean hasMid) {
        if (i == halfLen) {
            String candidate = buildPalindrome(left, halfLen, halfCount, midChar, hasMid);
            return candidate.compareTo(target) > 0 ? candidate : "";
        }

        int tIdx = target.charAt(i) - 'a';

        // Iterate c in ascending order so the first valid answer is lexicographically smallest
        for (int c = 0; c < 26; c++) {
            if (halfCount[c] == 0) {
                continue;
            }

            // If c < target[i], even the largest possible completion will be < target
            if (c < tIdx) {
                continue;
            }

            halfCount[c]--;
            left[i] = (char) ('a' + c);

            if (c > tIdx) {
                // Already strictly greater at index i; fill remaining slots smallest-first
                String candidate = buildPalindrome(left, i + 1, halfCount, midChar, hasMid);
                if (candidate.compareTo(target) > 0) {
                    halfCount[c]++;
                    return candidate;
                }
            } else {
                // c == tIdx: keep matching target[i] and continue to i + 1
                String ans = dfs(i + 1, halfLen, left, halfCount, target, midChar, hasMid);
                if (!ans.isEmpty()) {
                    halfCount[c]++;
                    return ans;
                }
            }

            halfCount[c]++;
        }

        return "";
    }

    private String buildPalindrome(char[] left, int filled, int[] remCount,
                                   char midChar, boolean hasMid) {
        int halfLen = left.length;
        int[] tempCount = remCount.clone();
        char[] full = new char[halfLen * 2 + (hasMid ? 1 : 0)];

        for (int i = 0; i < filled; i++) {
            full[i] = left[i];
        }

        int idx = filled;
        for (int c = 0; c < 26; c++) {
            while (tempCount[c] > 0) {
                full[idx++] = (char) ('a' + c);
                tempCount[c]--;
            }
        }

        if (hasMid) {
            full[halfLen] = midChar;
        }

        for (int i = 0; i < halfLen; i++) {
            full[full.length - 1 - i] = full[i];
        }

        return new String(full);
    }
}

        

