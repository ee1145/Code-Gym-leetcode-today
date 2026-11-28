/*
题目：Max Area of Island
算法：DFS（和 Number of Islands 同一个模板）
合同：dfs(r, c) 返回从 (r, c) 出发能淹掉的陆地格子数（岛的面积）

步骤：
1. 扫描每个格子，遇到 1：
   area = dfs(r, c)，更新 maxArea
2. 返回 maxArea

dfs(r, c)：
   出界 → 0
   不是 1（水或已淹）→ 0
   淹掉（改成 0）
   面积 = 1 + 四个方向的 dfs

情况 → 代码细节：
   斜着不连通 → 只走上下左右 4 个方向
   同一格不能数两次 → 先淹掉再递归
   没有岛 → maxArea 初始为 0

复杂度：时间 O(m×n)，空间 O(m×n)
易错：值是 int 1，不是 char '1'
*/
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int maxArea = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    int area = dfs(grid, r, c);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return 0;
        }
        if (grid[r][c] != 1) {
            return 0;
        }

        grid[r][c] = 0;

        int area = 1;
        area += dfs(grid, r + 1, c);
        area += dfs(grid, r - 1, c);
        area += dfs(grid, r, c + 1);
        area += dfs(grid, r, c - 1);
        return area;
    }
}