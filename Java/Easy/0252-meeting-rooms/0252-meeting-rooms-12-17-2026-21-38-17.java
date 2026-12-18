/*
 * Algorithm: 排序 + 检查相邻，按开始时间排好后，后一个会议开始时前一个必须已经结束
 *
 * Example: intervals = [[0,30],[5,10],[15,20]]
 *
 *          0    5    10   15   20        30
 *          ■─────────────────────────────■   [0,30]
 *               ■────■                        [5,10]
 *                         ■────■              [15,20]
 *
 * Step 1. 按 start 升序排序
 *         [[0,30],[5,10],[15,20]]（本来就有序）
 *
 * Step 2. 从第 2 个会议开始，和前一个比：start < 前一个 end → 冲突，返回 false
 *         i   当前     前一个    比较        结果
 *         1   [5,10]   [0,30]    5 < 30     冲突 → false
 *
 * Step 3. 都没冲突 → 返回 true
 *         边界：结束时间 = 下一个开始时间不算冲突，所以用 <，不用 <=
 *               例: [[1,5],[5,10]] → 5 < 5 不成立 → true
 */
class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }
        return true;
    }
}