class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        java.util.Arrays.fill(lastPos, -1);

        long curr = 0;
        long total = 0;  

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            curr += (i - lastPos[c]);
            lastPos[c] = i;
            total += curr;
        }

        return total;
    }
}
 
        
    
