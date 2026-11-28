
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        // Find maximum factor and minimum price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Count all item types whose factors are multiples
        for (int i = 1; i <= maxFactor; i++) {
            for (int j = 2 * i; j <= maxFactor; j += i) {
                freq[i] += freq[j];
            }
        }

        // Sort items by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long answer = 0;

        // Process profitable purchases (each gives 2 copies)
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            // Two cheapest normal items are better or equal
            if (price > 2L * minPrice) {
                break;
            }

            // Number of possible free-item rewards
            int gain = freq[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            // Maximum boosted purchases affordable
            long take = Math.min(gain, remaining / price);

            answer += 2L * take;
            remaining -= take * price;
        }

        // Spend remaining budget on the cheapest item
        answer += remaining / minPrice;

        return (int) answer;
    }
}
