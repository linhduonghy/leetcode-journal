package _3970_Shortest_Path_With_At_Most_K_Consecutive_Identical_Characters;

import java.util.*;

// 3970. Shortest Path With At Most K Consecutive Identical Characters
class Solution {

    class EV {
        int vert;
        int weight;

        public EV(int vert, int weight) {
            this.vert = vert;
            this.weight = weight;
        }
    }

    class Node {
        int dist;
        int vert;
        int count;

        public Node(int dist, int vert, int count) {
            this.dist = dist;
            this.vert = vert;
            this.count = count;
        }

        public int getDist() {
            return dist;
        }
    }

    public int shortestPath(int n, int[][] edges, String labels, int k) {

        if (n == 1) {
            return 0;
        }

        List<List<EV>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(new EV(e[1], e[2]));
        }

        int[][] dist = new int[n][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparing(Node::getDist));
        pq.offer(new Node(0, 0, 1));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.dist > dist[cur.vert][cur.count]) {
                continue;
            }

            for (EV next : adj.get(cur.vert)) {
                int newCount = 1;
                if (labels.charAt(next.vert) == labels.charAt(cur.vert)) {
                    newCount += cur.count;
                }

                if (newCount > k) {
                    continue;
                }

                int newDist = cur.dist + next.weight;
                if (newDist < dist[next.vert][newCount]) {
                    dist[next.vert][newCount] = newDist;
                    pq.offer(new Node(newDist, next.vert, newCount));
                }
            }
        }

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i <= k; i++) {
            if (ans > dist[n - 1][i]) {
                ans =  dist[n - 1][i];
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

}