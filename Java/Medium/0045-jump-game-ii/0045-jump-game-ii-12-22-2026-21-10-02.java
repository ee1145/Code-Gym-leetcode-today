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
        int jumps = 0;
        int left = 0;     // 当前这一组的左边界
        int right = 0;    // 当前这一组的右边界

        while (right < nums.length - 1) {          // 终点还不在这一组里
            int farthest = 0;
            for (int i = left; i <= right; i++) {  // 看这一组里每个位置
                farthest = Math.max(farthest, i + nums[i]);
            }
            left = right + 1;                      // 下一组从这组后面开始
            right = farthest;                      // 到最远能跳到的地方结束
            jumps++;                               // 跳了一次
        }
        return jumps;
    }
}