/*
题目：Surrounded Regions
算法：DFS，从边界反向出发
合同：markSafe(r, c) 把和 (r, c) 相连的 'O' 都标成 '#'（无返回值）
  出界 → return
  不是 'O' → return
  标成 '#'，再往四个方向递归

步骤：
1. 遍历四条边（左右两列、上下两行），每个格子调用 markSafe
2. 遍历全图：'O' → 'X'（被围住），'#' → 'O'（安全，恢复）

复杂度：时间 O(m×n)，空间 O(m×n)
易错：字母 'O' 不是数字 '0'；翻转用 if / else if
*/
class Solution {
    public void solve(char[][] board) {
        // rows, cols
        int rows = board.length;
        int cols = board[0].length;

        // 左右两列
        for (int i = 0; i < rows; i++) {
            markSafe(board, i, 0);
            markSafe(board, i, cols - 1);
        }

        // 上下两行
        for (int j = 0; j < cols; j++) {
            markSafe(board, 0, j);
            markSafe(board, rows - 1, j);
        }
        // 遍历全图翻转
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                } else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    private void markSafe(char[][] board, int r, int c) {
        // 出界 → return
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) {
            return;
        }

        // 不是 'O' → return
        if (board[r][c] != 'O') {
            return;
        }

        // 标记 '#'
        board[r][c] = '#';

        // 四个方向
        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
        
    }
}