package _1202_Smallest_String_With_Swaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        List<List<Integer>> graph = new ArrayList<List<Integer>>();

        int n = s.length();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            graph.get(pair.get(0)).add(pair.get(1));
            graph.get(pair.get(1)).add(pair.get(0));
        }

        boolean[] visited = new boolean[n];
        List<List<Integer>> connectedComponents = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> comp = new ArrayList<>();
                dfs(i, comp, graph, visited);
                connectedComponents.add(comp);
            }
        }

        char[] sortedStr = new char[n];
        for (List<Integer> comp : connectedComponents) {

            int len = comp.size();
            char[] sortedCompValue = new char[len];

            for (int i = 0; i < len; i++) {
                sortedCompValue[i] = s.charAt(comp.get(i));
            }

            Arrays.sort(sortedCompValue);
            Collections.sort(comp);

            for (int i = 0; i < len; i++) {
                sortedStr[comp.get(i)] = sortedCompValue[i];
            }

        }

        return new String(sortedStr);
    }

    void dfs(int u, List<Integer> comp, List<List<Integer>> graph, boolean[] visited) {
        visited[u] = true;
        comp.add(u);
        for (Integer v : graph.get(u)) {
            if (!visited[v]) {
                dfs(v, comp, graph, visited);
            }
        }
    }
}