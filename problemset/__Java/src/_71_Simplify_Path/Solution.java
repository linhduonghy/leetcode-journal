package _71_Simplify_Path;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class Solution {
    public String simplifyPath(String path) {

        Deque<String> st = new ArrayDeque<>();

        int i = 1, n = path.length();
        while (i < n) {

            if (path.charAt(i) == '/') {
                i += 1;
                continue;
            }

            int j = i;
            while (j < n && path.charAt(j) != '/') {
                j += 1;
            }
            addPath(st, path.substring(i, j));

            i = j;
        }

        List<String> res = new ArrayList<>(st.size());

        while (!st.isEmpty()) {
            res.add(st.pop());
        }

        return "/" + String.join("/", res.reversed());
    }

    private void addPath(Deque<String> st, String p) {
        if (p.length() == 1 && p.charAt(0) == '.') {
            return;
        }
        if (p.length() == 2 && p.charAt(0) == '.' && p.charAt(1) == '.') {
            if (!st.isEmpty()) {
                st.pop();
            }
        } else {
            st.push(p);
        }
    }
}
