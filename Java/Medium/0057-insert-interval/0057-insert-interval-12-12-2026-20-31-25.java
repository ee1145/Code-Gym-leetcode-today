/*
 * Three-phase linear scan — 左边原样放，重叠的合并进新区间，右边原样放
 *
 * Data:
 *   result     -> List<int[]>，按顺序放结果区间
 *   start, end -> 正在合并的新区间（会被重叠区间撑大）
 *   i          -> 当前看到第几个原区间（三段共用，一直往后走）
 *
 * Steps:
 *   1. 左边：intervals[i].end < start → 原样放进 result
 *   2. 重叠：intervals[i].start <= end → start 取 min，end 取 max
 *   3. 放进合并后的 [start, end]
 *   4. 右边：剩下的原样放进 result
 *   5. List 转成 int[][] 返回
 */
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int n = intervals.length;
        int i = 0;
        int start = newInterval[0];
        int end = newInterval[1];

        // 段 1：左边，不重叠
        while (i < n && intervals[i][1] < start) {
            result.add(intervals[i]);
            i++;
        }

        // 段 2：重叠，合并
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        result.add(new int[]{start, end});

        // 段 3：右边，不重叠
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        // 段 4：转成数组
        return result.toArray(new int[0][]);
    }
}