import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        
        // Step 1: Find the cheapest item price and the maximum factor.
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }
        
        // Step 2: Calculate the count of multiples for each factor using a sieve-like approach.
        int[] mult = new int[maxFactor + 1];
        for (int[] item : items) {
            mult[item[0]]++;
        }
        
        for (int i = 1; i <= maxFactor; i++) {
            if (mult[i] > 0) {
                for (int multiple = 2 * i; multiple <= maxFactor; multiple += i) {
                    mult[i] += mult[multiple];
                }
            }
        }
        
        // Step 3: Collect bonus candidates (items with free copies and price <= 2 * minPrice).
        TreeMap<Long, Long> costCount = new TreeMap<>();
        for (int[] item : items) {
            long cost = item[1];
            long cap = mult[item[0]] - 1; // max free items from buying this item type once
            if (cap > 0 && cost <= 2L * minPrice) {
                costCount.put(cost, costCount.getOrDefault(cost, 0L) + cap);
            }
        }
        
        // Step 4: Greedily buy bonus copies, cheapest first.
        long totalCopies = 0;
        long remainingBudget = budget;
        
        for (Map.Entry<Long, Long> entry : costCount.entrySet()) {
            long cost = entry.getKey();
            long count = entry.getValue();
            
            long include = Math.min(count, remainingBudget / cost);
            totalCopies += 2 * include; // 1 purchased + 1 free per unit
            remainingBudget -= include * cost;
        }
        
        // Step 5: Spend any remaining budget on the cheapest item.
        totalCopies += remainingBudget / minPrice;
        
        return (int) totalCopies;
    }
}