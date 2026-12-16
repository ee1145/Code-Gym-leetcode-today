/*
 * Algorithm: 排序 + 合并，按 start 排好后，每个区间只和结果里最后一个比，重叠就撑大它的 end
 *
 * Example: intervals = [[1,3],[2,6],[8,10],[15,18]]
 *
 *          1  2  3  4  5  6  7  8  9  10 ... 15 16 17 18
 *          ■─────■                                        [1,3]
 *             ■────────────■                              [2,6]
 *                               ■─────■                   [8,10]
 *                                            ■────────■   [15,18]
 *
 * Step 1. 按 start 升序排序（输入可能是乱序）
 *         [[1,3],[2,6],[8,10],[15,18]]（本来就有序，不变）
 *
 * Step 2. 遍历每个区间，和 result 的最后一个 last 比较
 *         - result 为空                → 直接放
 *         - start <= last.end（重叠）  → last.end = max(last.end, end)
 *         - 否则（不重叠）             → 直接放
 *         区间      last     比较           result
 *         [1,3]     —        空             [[1,3]]
 *         [2,6]     [1,3]    2 <= 3 重叠    [[1,6]]
 *         [8,10]    [1,6]    8 <= 6 ✗       [[1,6],[8,10]]
 *         [15,18]   [8,10]   15 <= 10 ✗     [[1,6],[8,10],[15,18]]
 *
 * Step 3. List 转 int[][] 返回
 *         边界 1：端点相碰要合并 → 用 <=
 *                 例: [[1,4],[4,5]] → 4 <= 4 → [[1,5]]
 *         边界 2：包含关系要用 max，不能直接覆盖 end
 *                 例: [[1,10],[2,3]] → max(10,3) = 10 → [[1,10]]
 */
class Solution {
    public int[][] merge(int[][] intervals) {
        // 段 1：排序
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // 段 2：合并
        List<int[]> result = new ArrayList<>();
        for (int[] interval : intervals) {
            if (result.isEmpty()) {
                result.add(interval);
                continue;
            }

            int[] last = result.get(result.size() - 1);
            if (interval[0] <= last[1]) {
                last[1] = Math.max(last[1], interval[1]);
            } else {
                result.add(interval);
            }
        }

        // 段 3：转数组
        return result.toArray(new int[0][]);
    }
}