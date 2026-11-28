class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        
        // 1. Count frequency of each factor (1 <= factor_i <= n)
        int[] freq = new int[n + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        
        // 2. Compute multiples count for each factor in O(N log N)
        int[] multiples = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                multiples[f] += freq[m];
            }
        }
        
        // 3. Pair each item's price with its gain (multiples - 1)
        int[][] itemsWithGain = new int[n][2];
        int minPrice = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];
            itemsWithGain[i][0] = price;
            itemsWithGain[i][1] = multiples[factor] - 1;
            minPrice = Math.min(minPrice, price);
        }
        
        // 4. Sort items by price ascending
        Arrays.sort(itemsWithGain, Comparator.comparingInt(a -> a[0]));
        
        long remBudget = budget;
        long boostedCopies = 0;
        // Baseline: spend the entire budget on the single cheapest item (value 1 each)
        long maxItems = remBudget / minPrice;
        
        for (int[] item : itemsWithGain) {
            long price = item[0];
            long gain = item[1];
            
            if (gain == 0) continue;
            // If 2 copies of the cheapest item cost <= 1 boosted copy, stop taking boosted copies
            if (price >= 2L * minPrice) break;
            if (remBudget < price) break;
            
            long canBuy = Math.min(gain, remBudget / price);
            remBudget -= canBuy * price;
            boostedCopies += canBuy * 2;
            
            // Evaluate total items if we spend all remaining budget on the cheapest item
            maxItems = Math.max(maxItems, boostedCopies + (remBudget / minPrice));
        }
        
        return (int) maxItems;
    }
}