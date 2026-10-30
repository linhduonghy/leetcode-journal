package _406_Queue_Reconstruction_by_Height;

import java.util.*;

// 406. Queue Reconstruction by Height
class Solution {

    public int[][] reconstructQueue(int[][] people) {

        int n = people.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o1[0] == o2[0] ? o1[1] - o2[1] : o1[0] - o2[0]);

        for (int i = 0; i < n; i++) {
            pq.offer(people[i]);
        }

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            indices.add(i);
        }

        int[][] res = new int[n][2];

        int cntLargest = 0;
        int largest = -1;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int pos = cur[1];
            if (cur[0] == largest) {
                cntLargest++;
            } else {
                largest = cur[0];
                cntLargest = 0;
            }
            pos -= cntLargest;
            res[indices.get(pos)] = cur;
            indices.remove(pos);
        }

        return res;
    }
}