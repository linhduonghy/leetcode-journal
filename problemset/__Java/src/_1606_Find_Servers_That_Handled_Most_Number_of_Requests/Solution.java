package _1606_Find_Servers_That_Handled_Most_Number_of_Requests;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeSet;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {

        int n = arrival.length;

        TreeSet<Integer> servers = new TreeSet<>();
        for (int i = 0; i < k; ++i) {
            servers.add(i);
        }

        int[] cnt = new int[k];

        PriorityQueue<int[]> wait = new PriorityQueue<>((o1, o2) -> o1[0] - o2[0]);

        for (int i = 0; i < n; ++i) {

            int cur = arrival[i];

            while (!wait.isEmpty() && wait.peek()[0] <= cur) {
                servers.add(wait.poll()[1]);
            }

            if (servers.isEmpty()) {
                continue;
            }

            int idx = i % k;
            int selected = -1;
            if (servers.contains(idx)) {
                selected = idx;
            } else {
                Integer greaterIdx = servers.ceiling(idx);
                if (greaterIdx != null) {
                    selected = greaterIdx;
                } else {
                    selected = servers.first();
                }
            }

            cnt[selected]++;
            servers.remove(selected);
            wait.add(new int[]{cur + load[i], selected});

        }

        int mx = -1;
        for (int i = 0; i < k; ++i) {
            if (mx < cnt[i]) {
                mx = cnt[i];
            }
        }

        List<Integer> rs = new ArrayList<>();
        for (int i = 0; i < k; ++i) {
            if (mx == cnt[i]) {
                rs.add(i);
            }
        }

        return rs;
    }
}