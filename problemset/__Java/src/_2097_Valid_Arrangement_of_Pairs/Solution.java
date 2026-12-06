package _2097_Valid_Arrangement_of_Pairs;

import java.util.*;

class Solution {

    Map<Integer, Deque<Integer>> adj = new HashMap<>();
    List<Integer> path = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> inDeg = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            inDeg.put(p[1], inDeg.getOrDefault(p[1], 0) + 1);
            outDeg.put(p[0], outDeg.getOrDefault(p[0], 0) + 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : outDeg.entrySet()) {
            if (e.getValue() - inDeg.getOrDefault(e.getKey(), 0) == 1) {
                start = e.getKey();
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; ++i) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int u) {
        Deque<Integer> neighbors = adj.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            dfs(neighbors.pop());
        }
        path.add(u);
    }
}