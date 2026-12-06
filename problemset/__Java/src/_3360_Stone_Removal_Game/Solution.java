package _3360_Stone_Removal_Game;


class Solution {
    public boolean canAliceWin(int n) {
        int cur = 10;
        
        while (n >= cur) {
            n -= cur;
            cur--;
        }

        return cur % 2 == 1;

    }
}