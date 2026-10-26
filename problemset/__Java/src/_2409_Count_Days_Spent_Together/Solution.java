package _2409_Count_Days_Spent_Together;

class Solution {

    static int[] days = new int[]{31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365};
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {

        int a0 = getDayInYear(arriveAlice);
        int a1 = getDayInYear(leaveAlice);
        int b0 = getDayInYear(arriveBob);
        int b1 = getDayInYear(leaveBob);

        if (b0 > a1 || a0 > b1) {
            return 0;
        }

        return Math.min(a1, b1) - Math.max(a0, b0) + 1;

    }

    private int getDayInYear(String date) {
        int month = Integer.parseInt(date.substring(0, 2));
        int day = Integer.parseInt(date.substring(3, 5));

        if (month == 1) {
            return day;
        }
        return day + days[month - 2];
    }
}
