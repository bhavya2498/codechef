// Problem: Sort Items by Groups Respecting Dependencies
// Platform: leetcode
// Rating/Difficulty: Hard
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
// Solved on: 2026-12-03T03:20:47.710Z


class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Give every ungrouped item a separate group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int before : beforeItems.get(i)) {

                itemGraph.get(before).add(i);
                itemIndegree[i]++;

                if (group[before] != group[i]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Topological sort of items
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Arrange items according to group order
        List<List<Integer>> resultGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            resultGroups.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            resultGroups.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : resultGroups.get(g)) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Topological sorting using Kahn's Algorithm
    public List<Integer> topoSort(List<List<Integer>> graph,
                                  int[] indegree, int size) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        return result;
    }
}
