import java.util.*;
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {
        // Step 1: Give separate groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Step 2: Create graphs for groups and items
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        // Step 3: Build dependency graphs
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
        // Step 4: Topologically sort groups
        List<Integer> sortedGroups =
            topologicalSort(groupGraph, groupIndegree);
        if (sortedGroups.size() != m) {
            return new int[0];
        }
        // Step 5: Topologically sort items
        List<Integer> sortedItems =
            topologicalSort(itemGraph, itemIndegree);
        if (sortedItems.size() != n) {
            return new int[0];
        }
        // Step 6: Store sorted items group-wise
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            map.put(i, new ArrayList<>());
        }
        for (int item : sortedItems) {
            map.get(group[item]).add(item);
        }
        // Step 7: Build final answer
        List<Integer> result = new ArrayList<>();
        for (int g : sortedGroups) {
            result.addAll(map.get(g));
        }
        // Convert list into array
        int[] answer = new int[n];
        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }
        return answer;
    }
    // Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        // Add nodes having no dependencies
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);
            for (int next : graph.get(current)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return result;
    }
}