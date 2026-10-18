package __content._weeklycontest_524;

import java.util.*;

public class C {

    class Node {
        int value;
        int depth;
        int parent;

        public Node(int value, int depth, int parent) {
            this.value = value;
            this.depth = depth;
            this.parent = parent;
        }
    }

    public int findColoredRoot(int[][] edges, String colors) {

        int n = colors.length();
        if (n == 1) {
            return 0;
        }

        int[] colorNums = new int[n];
        for (int i = 0; i < n; ++i) {
            char c = colors.charAt(i);
            if (c == 'R') {
                colorNums[i] = 0;
            } else if (c == 'B') {
                colorNums[i] = 1;
            } else {
                colorNums[i] = 2;
            }
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        List<Integer> roots = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (adj.get(i).size() == 1 || adj.get(i).size() == 2) {
                roots.add(i);
            }
        }

        for (int root : roots) {

            Queue<Node> q = new ArrayDeque<>();

            q.offer(new Node(root, 0, -1));
            boolean can = true;
            Set<Integer> visited = new HashSet<>();

            while (!q.isEmpty()) {
                Node node = q.poll();
                int u = node.value;
                int depth = node.depth;
                int parent = node.parent;
                visited.add(u);

                // color pattern
                if (colorNums[u] != (colorNums[root] + depth) % 3) {
                    can = false;
                    break;
                }

                // at most two children
                int numChildren = adj.get(u).size();
                if (parent != -1) {
                    numChildren -= 1;
                }
                if (numChildren > 2) {
                    can = false;
                    break;
                }

                for (int v : adj.get(u)) {
                    if (v != parent) {
                        q.offer(new Node(v, depth + 1, u));
                    }
                }

            }

            if (can && visited.size() == n) {
                return root;
            }
        }

        return -1;
    }

}
