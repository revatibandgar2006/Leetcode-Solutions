import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        int len = Math.min(n, 6);
        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses ||
                (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < len; i++) {
                int bulb = i + 1;
                boolean on = true;

                if ((mask & 1) != 0) on = !on;

                if ((mask & 2) != 0 && bulb % 2 == 0)
                    on = !on;

                if ((mask & 4) != 0 && bulb % 2 == 1)
                    on = !on;

                if ((mask & 8) != 0 && bulb % 3 == 1)
                    on = !on;

                if (on) state |= (1 << i);
            }

            set.add(state);
        }

        return set.size();
    }
}