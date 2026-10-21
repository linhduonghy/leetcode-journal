package _187_Repeated_DNA_Sequences;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {

    public List<String> findRepeatedDnaSequences(String s) {

        Set<String> seen = new HashSet<>();
        Set<String> res = new HashSet<>();

        for (int i = 10; i <= s.length(); ++i) {
            String sub = s.substring(i - 10, i);
            if (seen.contains(sub)) {
                res.add(sub);
            } else {
                seen.add(sub);
            }
        }

        return res.stream().toList();

    }
}
