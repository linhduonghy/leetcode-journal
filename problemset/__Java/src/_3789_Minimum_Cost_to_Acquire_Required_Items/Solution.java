package _3789_Minimum_Cost_to_Acquire_Required_Items;

class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {

        if (costBoth < cost1 + cost2) {
            int minn = Math.min(need1, need2);
            return 1L * costBoth * minn
                    + 1L * Math.min(costBoth, cost2) * (need2 - minn)
                    + 1L * Math.min(costBoth, cost1) * (need1 - minn);
        } else {
            return 1L * cost1 * need1
                    + 1L * cost2 * need2;
        }

    }
}