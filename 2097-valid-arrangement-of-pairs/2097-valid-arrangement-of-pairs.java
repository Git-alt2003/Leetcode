import java.util.*;

class Solution {
    private Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }


        int startNode = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        dfs(startNode);

        Collections.reverse(result);
        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v);
            result.add(new int[]{u, v});
        }
    }
}

        

