/*
 * Algorithm: Bellman-Ford 限制轮数，第 i 轮 = 最多坐 i 班飞机，每轮只用上一轮的价格
 *
 * Example: n = 4, src = 0, dst = 3, k = 1
 *          flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]]
 *
 *               0 ───100──→ 1
 *               ↑         ╱ │
 *            100│    100╱   │600
 *               │     ↙     ↓
 *               2 ───200──→ 3
 *
 * Step 1. prices 全设为 ∞，prices[src] = 0
 *         prices = [0, ∞, ∞, ∞]
 *
 * Step 2. 做 k+1 轮：temp = prices 的副本
 *         每条航班 from→to：prices[from] 不是 ∞ 且 prices[from]+price < temp[to] → 更新 temp[to]
 *         一轮结束 prices = temp
 *         轮次   更新                        prices
 *         1      城市1 = 100                 [0, 100, ∞, ∞]
 *         2      城市2 = 200，城市3 = 700     [0, 100, 200, 700]
 *
 * Step 3. prices[dst] 还是 ∞ → 返回 -1，否则返回 prices[dst]
 *         答案 700（0→1→2→3 = 400 要坐 3 班，超过 k+1 = 2 班）
 *         边界：到不了终点 → -1
 *               例: n=3, [[0,1,100]], src=0, dst=2, k=1 → -1
 */
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // 段 1：初始化
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        // 段 2：做 k+1 轮
        for (int round = 0; round <= k; round++) {
            int[] temp = prices.clone();

            for (int[] f : flights) {
                int from = f[0];
                int to = f[1];
                int price = f[2];

                if (prices[from] == Integer.MAX_VALUE) {
                    continue;
                }
                if (prices[from] + price < temp[to]) {
                    temp[to] = prices[from] + price;
                }
            }
            prices = temp;
        }

        // 段 3：返回结果
        if (prices[dst] == Integer.MAX_VALUE) {
            return -1;
        }
        return prices[dst];
    }
}