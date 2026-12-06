package _1203_Sort_Items_by_Groups_Respecting_Dependencies;

import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        List<Collection<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (Integer item : beforeItems.get(i)) {
                itemGraph.get(item).add(i);
            }
        }

        int groupSize = m;
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                group[i] = groupSize++;
            }
        }

        List<Collection<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < groupSize; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int u = 0; u < n; ++u) {
            for (Integer v : itemGraph.get(u)) {
                if (group[u] != group[v]) {
                    groupGraph.get(group[u]).add(group[v]);
                }
            }
        }

        List<Integer> grOrder = topologySort(groupSize, groupGraph);
        if (grOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topologySort(n, itemGraph);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> grItemOrder = new ArrayList<>();
        for (int i = 0; i < groupSize; ++i) {
            grItemOrder.add(new ArrayList<>());
        }

        for (Integer item : itemOrder) {
            grItemOrder.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : grOrder) {
            for (int item : grItemOrder.get(g)) {
                ans[idx++] = item;
            }
        }

        return ans;

    }

    private List<Integer> topologySort(int n, List<Collection<Integer>> graph) {

        int[] inDegree = new int[n];
        for (int u = 0; u < n; u++) {
            for (int v : graph.get(u)) {
                inDegree[v]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            if (inDegree[u] == 0) {
                q.offer(u);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : graph.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        if (order.size() != n) {
            return Collections.emptyList();
        }

        return order;

    }
}