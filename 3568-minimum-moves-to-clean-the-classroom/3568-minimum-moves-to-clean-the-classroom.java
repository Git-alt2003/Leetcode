import java.util.*;

class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();

        int startR = -1, startC = -1;
        int[][] litterIndex = new int[m][n];
        for (int[] row : litterIndex) {
            Arrays.fill(row, -1);
        }

        int litterCount = 0;
        for (int r = 0; r < m; r++) {
            String rowStr = classroom[r];
            for (int c = 0; c < n; c++) {
                char ch = rowStr.charAt(c);
                if (ch == 'S') {
                    startR = r;
                    startC = c;
                } else if (ch == 'L') {
                    litterIndex[r][c] = litterCount++;
                }
            }
        }

        int fullMask = (1 << litterCount) - 1;
        if (fullMask == 0) {
            return 0; // No litter to collect
        }

        // bestEnergy[r][c][mask] stores the max energy remaining when visiting (r, c, mask)
        int[][][] bestEnergy = new int[m][n][1 << litterCount];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                Arrays.fill(bestEnergy[r][c], -1);
            }
        }

        ArrayDeque<int[]> queue = new ArrayDeque<>();
        // State: {r, c, mask, remEnergy, moves}
        queue.offer(new int[]{startR, startC, 0, energy, 0});
        bestEnergy[startR][startC][0] = energy;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            int mask = curr[2];
            int remEnergy = curr[3];
            int moves = curr[4];

            if (remEnergy == 0 && classroom[r].charAt(c) != 'R') {
                continue;
            }

            for (int d = 0; d < 4; d++) {
                int nr = r + DR[d];
                int nc = c + DC[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                char cell = classroom[nr].charAt(nc);
                if (cell == 'X') {
                    continue;
                }

                int nextMask = mask;
                if (cell == 'L') {
                    nextMask |= (1 << litterIndex[nr][nc]);
                }

                int nextMoves = moves + 1;
                if (nextMask == fullMask) {
                    return nextMoves;
                }

                int nextEnergy = remEnergy - 1;
                if (cell == 'R') {
                    nextEnergy = energy;
                }

                if (nextEnergy > bestEnergy[nr][nc][nextMask]) {
                    bestEnergy[nr][nc][nextMask] = nextEnergy;
                    queue.offer(new int[]{nr, nc, nextMask, nextEnergy, nextMoves});
                }
            }
        }

        return -1;
    }
}

        

