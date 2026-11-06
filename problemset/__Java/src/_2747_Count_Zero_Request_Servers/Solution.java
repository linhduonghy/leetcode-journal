package _2747_Count_Zero_Request_Servers;

import java.util.*;

class Solution {

    public int[] countServers(int n, int[][] logs, int x, int[] queries) {

        Arrays.sort(logs, (o1, o2) -> o1[1] - o2[1]);

        int q = queries.length;
        int len = logs.length;

        int[][] qs = new int[q][2];
        for (int i = 0; i < q; ++i) {
            qs[i] = new int[] {queries[i], i};
        }
        Arrays.sort(qs, (o1, o2) -> o1[0] - o2[0]);

        int[] res = new int[q];

        Map<Integer, Integer> inTimeServer = new HashMap<>();
        int left = 0, right = 0;

        for (int i = 0; i < q; ++i) {

            while (left < len && qs[i][0] - x > logs[left][1]) {
                int c = inTimeServer.getOrDefault(logs[left][0], 0);
                if (c <= 1) {
                    inTimeServer.remove(logs[left][0]);
                } else {
                    inTimeServer.put(logs[left][0], c - 1);
                }
                left += 1;
            }

            if (right < left) {
                right = left;
            }

            while (right < len && logs[right][1] <= qs[i][0]) {
                int c = inTimeServer.getOrDefault(logs[right][0], 0);
                inTimeServer.put(logs[right][0], c + 1);
                right += 1;
            }

            res[qs[i][1]] = n - inTimeServer.size();
        }

        return res;
    }
}



