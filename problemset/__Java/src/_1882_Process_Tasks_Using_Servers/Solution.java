package _1882_Process_Tasks_Using_Servers;

import java.util.PriorityQueue;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[0] == o2[0] ? o1[1] - o2[1] : o1[0] - o2[0]);
        int sn = servers.length;
        for (int i = 0; i < sn; ++i) {
            pq.offer(new int[]{servers[i], i});
        }

        PriorityQueue<int[]> wait = new PriorityQueue<>((o1, o2) -> o1[0] - o2[0]);

        int n = tasks.length;
        int[] ans = new int[n];

        int timer = 0;
        for (int i = 0; i < n; ) {

            if (pq.isEmpty() && !wait.isEmpty() && wait.peek()[0] > timer) {
                timer = wait.peek()[0];
            }

            while (!wait.isEmpty() && wait.peek()[0] <= timer) {
                int[] p = wait.poll();
                pq.offer(new int[]{servers[p[1]], p[1]});
            }

            int j = i;
            while (j < n && j <= timer && !pq.isEmpty()) {
                int[] s = pq.poll();
                wait.offer(new int[]{timer + tasks[j], s[1]});

                ans[j] = s[1];
                j++;
            }

            i = j;

            timer++;
        }

        return ans;
    }
}