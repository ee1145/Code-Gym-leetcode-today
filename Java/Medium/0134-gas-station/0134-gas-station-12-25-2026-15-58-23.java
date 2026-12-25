/*
 * Algorithm: 贪心，总油量 ≥ 总花费就一定有解；油箱一变负，起点就跳到下一站
 *
 * Example: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
 *
 *          站:    0    1    2    3    4
 *          净:   -2   -2   -2   +3   +3
 *                              ↑
 *                            答案 3
 *
 * Step 1. total = 0, tank = 0, start = 0
 *
 * Step 2. 遍历每站：diff = gas[i] - cost[i]，total 和 tank 都加上 diff
 *         tank < 0 → start = i + 1，tank = 0
 *         i   diff   total   tank       start
 *         0   -2     -2      -2 → 0     1
 *         1   -2     -4      -2 → 0     2
 *         2   -2     -6      -2 → 0     3
 *         3   +3     -3       3         3
 *         4   +3      0       6         3
 *
 * Step 3. total < 0 → -1，否则返回 start
 *         边界：总油不够
 *               例: gas = [2,3,4], cost = [3,4,3]，total = -1 → -1
 */
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        // 段 1：初始化
        int total = 0;
        int tank = 0;
        int start = 0;

        // 段 2：开车往右走，没油就换起点
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        // 段 3：总油量判断
        if (total < 0) {
            return -1;
        }
        return start;
    }
}