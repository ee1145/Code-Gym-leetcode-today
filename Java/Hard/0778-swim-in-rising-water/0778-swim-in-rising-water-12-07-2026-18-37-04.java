/*
 * Dijkstra (minimax)：每次扩展"到达时间"最小的格子，到达时间 = 路径上的最大高度
 *
 * Data:
 *   heap        -> Cell(time, r, c)   time = 到达 (r,c) 的最早时间
 *   visited[r][c] -> 该格的最早时间是否已经确定（已弹出过）
 *
 * Steps:
 *   1. 起点 Cell(grid[0][0], 0, 0) 入堆
 *   2. 弹出 time 最小的 Cell；已访问就跳过；是终点就返回 time
 *   3. 标记访问；4 个邻居（在界内且未访问）入堆，time = max(cur.time, grid[nr][nc])
 */
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    record Cell(int time, int r, int c) {}

    public int swimInWater(int[][] grid) {
        // A. 初始化
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<Cell> heap = new PriorityQueue<>(Comparator.comparingInt(Cell::time));
        heap.offer(new Cell(grid[0][0], 0, 0));

        while (!heap.isEmpty()) {
            // B. 弹出 + 去重 + 终点判断
            Cell cur = heap.poll();
            if (visited[cur.r()][cur.c()]) {
                continue;
            }
            visited[cur.r()][cur.c()] = true;
            if (cur.r() == n - 1 && cur.c() == n - 1) {
                return cur.time();
            }

            // C. 扩展邻居
            for (int[] d : DIRS) {
                int nr = cur.r() + d[0];
                int nc = cur.c() + d[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                    continue;
                }
                if (visited[nr][nc]) {
                    continue;
                }
                int nextTime = Math.max(cur.time(), grid[nr][nc]);
                heap.offer(new Cell(nextTime, nr, nc));
            }
        }
        return -1;
    }
}