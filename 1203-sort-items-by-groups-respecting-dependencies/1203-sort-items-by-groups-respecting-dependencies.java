import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give each ungrouped item (-1) its own unique group ID
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // 2. Build item dependency graph and group dependency graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[totalGroups];
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                // Item edge: prev -> curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                // Group edge: group[prev] -> group[curr] if different groups
                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topologically sort groups and items
        List<Integer> sortedGroups = topoSort(totalGroups, groupGraph, groupInDegree);
        if (sortedGroups.isEmpty()) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(n, itemGraph, itemInDegree);
        if (sortedItems.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket sorted items by group, then emit in sorted group order
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int g = 0; g < totalGroups; g++) {
            groupedItems.put(g, new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(int numNodes, List<? extends Collection<Integer>> adj, int[] inDegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(numNodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return order.size() == numNodes ? order : Collections.emptyList();
    }
}

        

