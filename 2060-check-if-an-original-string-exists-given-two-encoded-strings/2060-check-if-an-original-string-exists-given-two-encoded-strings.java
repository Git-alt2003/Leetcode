
import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Set<Long> visited = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0, visited);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Set<Long> visited) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        // Pack (i, j, diff + 1000) into a single long key for memoization
        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 1000L);
        if (!visited.add(key)) {
            return false;
        }

        // 1. Expand digit runs in s1 (adds to diff)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 2. Expand digit runs in s2 (subtracts from diff)
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, visited)) {
                    return true;
                }
            }
            return false;
        }

        // 3. B
        if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                return dfs(s1, s2, i + 1, j + 1, 0, visited);
            }
            return false;
        }

        if (diff > 0) {
            // s1 is ahead by `diff` chars -> consume a letter from s2
            return j < m && !Character.isDigit(s2.charAt(j))
                    && dfs(s1, s2, i, j + 1, diff - 1, visited);
        } else {
            // s2 is ahead by `-diff` chars -> consume a letter from s1
            return i < n && !Character.isDigit(s1.charAt(i))
                    && dfs(s1, s2, i + 1, j, diff + 1, visited);
        }
    }
}
        

