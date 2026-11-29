class Solution {
    public int distinctSubseqII(String s) {
        final int MOD = 1_000_000_007;
        long[] endWith = new long[26];
        long total = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            long newEnd = (1 + total) % MOD;
            total = (total - endWith[idx] + newEnd + MOD) % MOD;
            endWith[idx] = newEnd;
        }

        return (int) total;
    }
}

        

