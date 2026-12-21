/*
 * Algorithm: 贪心，一路维护"最远能到哪"，走到范围外面就说明断了
 *
 * Example: nums = [2, 3, 1, 1, 4]
 *
 *          下标:  0   1   2   3   4
 *          nums:  2   3   1   1   4
 *                 └─1→┘
 *                     └─────3───→┘   到终点
 *
 * Step 1. maxReach = 0（一开始只能站在下标 0）
 *
 * Step 2. 遍历每个下标 i：
 *         i > maxReach → 这里都到不了 → 返回 false
 *         否则 maxReach = max(maxReach, i + nums[i])
 *         i   i+nums[i]   maxReach
 *         0   2           2
 *         1   4           4
 *         2   3           4
 *         3   4           4
 *         4   8           8
 *
 * Step 3. 走完都没断 → 返回 true
 *         边界：被 0 卡住
 *               例: [3,2,1,0,4] → maxReach 停在 3，i=4 > 3 → false
 */
class Solution {
    public boolean canJump(int[] nums) {
        // 段 1：初始化
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            // 段 2：到不了这里就失败
            if (i > maxReach) {
                return false;
            }
            // 段 3：更新最远能到的位置
            maxReach = Math.max(maxReach, i + nums[i]);
        }

        // 段 4：没有断，能到终点
        return true;
    }
}