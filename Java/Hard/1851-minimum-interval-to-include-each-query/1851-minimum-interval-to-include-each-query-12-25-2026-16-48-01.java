/*
 * Algorithm: 排序 + 最小堆，查询从小到大处理；开门（left <= q）的区间进堆，关门（right < q）的踢掉，堆顶就是最小区间
 *
 * Example: intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
 *
 *                 1  2  3  4  5  6
 *          [1,4]  ●━━━━━━━━●              大小 4
 *          [2,4]     ●━━━━━●              大小 3
 *          [3,6]        ●━━━━━━━━●        大小 4
 *          [4,4]           ●              大小 1
 *          q:        ↑  ↑  ↑  ↑
 *
 * Step 1. 区间按 left 排序
 *         [1,4] [2,4] [3,6] [4,4]
 *
 * Step 2. 查询带上原始下标 {值, 下标}，按值排序
 *         {2,0} {3,1} {4,2} {5,3}
 *
 * Step 3. 最小堆放 {大小, right}，按大小排
 *
 * Step 4. 对每个查询 q：left <= q 的区间进堆；堆顶 right < q 就弹掉；堆顶大小就是答案
 *         q   进堆              踢掉                   堆顶      答案
 *         2   {4,r4} {3,r4}     —                      {3,r4}    3
 *         3   {4,r6}            —                      {3,r4}    3
 *         4   {1,r4}            —                      {1,r4}    1
 *         5   —                 {1,r4} {3,r4} {4,r4}   {4,r6}    4
 *
 * Step 5. 答案放回原始下标
 *         边界：没有区间盖住 q → 堆空 → -1
 *               例: intervals = [[1,8],[2,3],[2,5],[20,25]], q = 19 → -1
 */
class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // 段 1：区间按 left 排序
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // 段 2：查询带上原始下标，按值排序
        int m = queries.length;
        int[][] sortedQueries = new int[m][2];
        for (int j = 0; j < m; j++) {
            sortedQueries[j][0] = queries[j];
            sortedQueries[j][1] = j;
        }
        Arrays.sort(sortedQueries, Comparator.comparingInt(a -> a[0]));

        // 段 3：最小堆 {大小, right}，按大小排
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int[] result = new int[m];
        int i = 0;

        for (int[] query : sortedQueries) {
            int q = query[0];
            int index = query[1];

            // 段 4：开门的区间进堆
            while (i < intervals.length && intervals[i][0] <= q) {
                int size = intervals[i][1] - intervals[i][0] + 1;
                heap.offer(new int[]{size, intervals[i][1]});
                i++;
            }

            // 段 5：关门的区间踢掉
            while (!heap.isEmpty() && heap.peek()[1] < q) {
                heap.poll();
            }

            // 段 6：堆顶就是答案，放回原始位置
            if (heap.isEmpty()) {
                result[index] = -1;
            } else {
                result[index] = heap.peek()[0];
            }
        }
        return result;
    }
}