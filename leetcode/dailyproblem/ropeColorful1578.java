// package dailyproblem;

public class ropeColorful1578 {

    public int minCost(String colors, int[] neededTime) {
        int n = colors.length();
        int time = 0;
        for (int i = 1; i < n; i++) {
            if (colors.charAt(i - 1) == colors.charAt(i)) {
                time += Math.min(neededTime[i - 1], neededTime[i]);
                neededTime[i] = Math.max(neededTime[i - 1], neededTime[i]);
            }
        }
        return time;
    }
}
