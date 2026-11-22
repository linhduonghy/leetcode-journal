package __content.w529;

import java.util.*;

public class C {

    class Solution {
        public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {

            List<List<Edge>> graph = new ArrayList<>();
            for (int i = 0; i < n; ++i) {
                graph.add(new ArrayList<>());
            }

            for (int[] edge : edges) {
                graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
            }

            PriorityQueue<Long>[] arrivals = new PriorityQueue[n];
            for (int i = 0; i < n; ++i) {
                arrivals[i] = new PriorityQueue<>(Collections.reverseOrder());
            }


            long[] ans = new long[n];
            Arrays.fill(ans, -1);
            long[] time = new long[n];
            Arrays.fill(time, Long.MAX_VALUE);
            PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingLong(o -> o.time));
            pq.offer(new Node(0, 0));
            time[0] = 0;
            while (!pq.isEmpty()) {
                Node top = pq.poll();

                if (ans[top.vert] != -1) {
                    continue;
                }

                ans[top.vert] = top.time;

                for (Edge e : graph.get(top.vert)) {

                    int v = e.vert;
                    if (ans[v] != -1L) {
                        continue;
                    }

                    long arrivalTime = top.time + e.delay;

                    PriorityQueue<Long> vArrivals = arrivals[v];
                    arrivals[v].offer(arrivalTime);

                    if (vArrivals.size() > requiredSignals[v]) {
                        vArrivals.poll();
                    }

                    if (vArrivals.size() == requiredSignals[v]) {
                        long readyTime = vArrivals.peek();
                        if (time[v] > readyTime) {
                            time[v] = readyTime;
                            pq.offer(new Node(v, time[v]));
                        }
                    }

                }
            }
            return ans;
        }

    }
    class Edge {
        int vert;
        int delay;

        public Edge(int v, int d) {
            this.vert = v;
            this.delay = d;
        }
    }

    class Node {
        int vert;
        long time;

        public Node(int v, long time) {
            this.vert = v;
            this.time = time;
        }
    }


}
