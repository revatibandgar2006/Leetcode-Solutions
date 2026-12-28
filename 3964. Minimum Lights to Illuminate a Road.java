import java.util.*;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        Vector<Integer> diff = new Vector<>();

        for (int i = 0; i <= n; i++) {
            diff.add(0);
        }

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff.set(left, diff.get(left) + 1);
                diff.set(right + 1, diff.get(right + 1) - 1);
            }
        }

        int ans = 0;
        int cover = 0;

        for (int i = 0; i < n; i++) {
            cover += diff.get(i);

            if (cover == 0) {
                ans++;
                cover++;

                if (i + 3 < n) {
                    diff.set(i + 3, diff.get(i + 3) - 1);
                }
            }
        }

        return ans;
    }
}