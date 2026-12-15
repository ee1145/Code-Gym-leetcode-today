/*
 * Algorithm: 反向 DFS，从两个海边往高处爬，取交集
 *
 * Example:       P  P  P
 *             P  1  2  3  A
 *             P  8  9  4  A
 *             P  7  6  5  A
 *                A  A  A
 *
 * Data:
 *   pacific[r][c]  -> 能否流到太平洋
 *   atlantic[r][c] -> 能否流到大西洋
 *
 * Step 1. 左边+上边 dfs(pacific)，右边+下边 dfs(atlantic)
 * Step 2. dfs: 标记自己，邻居在界内且 >= 自己就继续
 *         pacific:  TTT / TTT / TTT
 *         atlantic: ..T / TTT / TTT
 * Step 3. 两边都是 T 的格子放进 result
 *         除 [0,0] [0,1] 外的 7 个
 */
class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        // Step 1: 左右两条边
        for (int r = 0; r < rows; r++) {
            dfs(heights, r, 0, pacific);
            dfs(heights, r, cols - 1, atlantic);
        }
        // Step 1: 上下两条边
        for (int c = 0; c < cols; c++) {
            dfs(heights, 0, c, pacific);
            dfs(heights, rows - 1, c, atlantic);
        }

        // Step 3: 取交集
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    // Step 2: 从海边往高处爬
    private void dfs(int[][] heights, int r, int c, boolean[][] visited) {
        if (visited[r][c]) {
            return;
        }
        visited[r][c] = true;

        for (int[] dir : DIRS) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (nr < 0 || nr >= heights.length || nc < 0 || nc >= heights[0].length) {
                continue;
            }
            if (heights[nr][nc] >= heights[r][c]) {
                dfs(heights, nr, nc, visited);
            }
        }
    }
}