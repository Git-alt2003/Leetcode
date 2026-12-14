class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;


        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int dLeft = (r + 1 < m && c - 1 >= 0) ? down[r + 1][c - 1] : 0;
                    int dMid  = (r + 1 < m) ? down[r + 1][c] : 0;
                    int dRight = (r + 1 < m && c + 1 < n) ? down[r + 1][c + 1] : 0;
                    down[r][c] = 1 + Math.min(dLeft, Math.min(dMid, dRight));
                    if (down[r][c] > 1) {
                        total += down[r][c] - 1;
                    }
                }
            }
        }


        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int uLeft = (r - 1 >= 0 && c - 1 >= 0) ? up[r - 1][c - 1] : 0;
                    int uMid  = (r - 1 >= 0) ? up[r - 1][c] : 0;
                    int uRight = (r - 1 >= 0 && c + 1 < n) ? up[r - 1][c + 1] : 0;
                    up[r][c] = 1 + Math.min(uLeft, Math.min(uMid, uRight));
                    if (up[r][c] > 1) {
                        total += up[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}

        
    
