/*
 * Algorithm: 贪心（BFS 按层），每一层是"跳 k 次能到的一段"，走到这层的右边界就必须再跳一次
 *
 * Example: nums = [2, 3, 1, 1, 4]
 *
 *          下标:   0  │  1   2  │  3   4
 *                 ────┼─────────┼────────
 *                 0 次│  1 次   │  2 次
 *
 * Step 1. jumps = 0, curEnd = 0, farthest = 0
 *
 * Step 2. i 从 0 走到 n-2：farthest = max(farthest, i + nums[i])
 *         i == curEnd → 这一层走完：jumps++，curEnd = farthest
 *         i   i+nums[i]   farthest   i==curEnd   jumps   curEnd
 *         0   2           2          ✓           1       2
 *         1   4           4                      1       2
 *         2   3           4          ✓           2       4
 *         3   4           4                      2       4
 *
 * Step 3. 返回 jumps
 *         边界：循环到 n-2 为止，站在终点上不用再跳
 *               例: [0] → 循环不执行 → 0
 */
class Solution {
    public int jump(int[] nums) {
        // 段 1：初始化
        int jumps = 0;
        int curEnd = 0;
        int farthest = 0;

        // 段 2：一边走一边找最远，到边界就跳
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == curEnd) {
                jumps++;
                curEnd = farthest;
            }
        }

        // 段 3：返回
        return jumps;
    }
}