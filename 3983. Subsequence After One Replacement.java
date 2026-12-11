class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Find earliest positions matching prefixes of s
        left[0] = -1;
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (left[i] == -2) {
                left[i + 1] = -2;
                continue;
            }

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = -2;
            } else {
                left[i + 1] = j;
                j++;
            }
        }

        // If s is already a subsequence, return true
        if (left[n] != -2) {
            return true;
        }

        // Find latest positions matching suffixes of s
        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            if (right[i + 1] == -2) {
                right[i] = -2;
                continue;
            }

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -2;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Try replacing each character of s
        for (int i = 0; i < n; i++) {
            if (left[i] != -2 && right[i + 1] != -2 &&
                left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}