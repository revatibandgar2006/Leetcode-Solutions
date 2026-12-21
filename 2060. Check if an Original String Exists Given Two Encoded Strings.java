
class Solution {
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[41][41][2001];
        return solve(s1, s2, 0, 0, 1000);
    }

    private boolean solve(String s1, String s2, int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        int balance = diff - 1000;

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Process digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Match unmatched characters from s1
        if (balance > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            if (solve(s1, s2, i, j + 1, diff - 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // Match unmatched characters from s2
        if (balance < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            if (solve(s1, s2, i + 1, j, diff + 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // Match both letters directly
        if (balance == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {
            if (solve(s1, s2, i + 1, j + 1, diff)) {
                return dp[i][j][diff] = true;
            }
        }

        return dp[i][j][diff] = false;
    }
}
