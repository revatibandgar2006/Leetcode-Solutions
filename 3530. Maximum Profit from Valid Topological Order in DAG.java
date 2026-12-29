import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        long[] dp = new long[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                int bit = 1 << v;

                if ((mask & bit) != 0) continue;

                if ((mask & prereq[v]) == prereq[v]) {

                    int newMask = mask | bit;

                    long profit = dp[mask]
                            + (long) score[v] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[total - 1];
    }
}