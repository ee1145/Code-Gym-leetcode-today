class Solution {
    private static final int INF = Integer.MAX_VALUE;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void wallsAndGates(int[][] rooms) {
        //define
        int rows = rooms.length;
        int cols = rooms[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        //Add all gates:
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (rooms[i][j] == 0) {
                    queue.offer(new int[] {i, j});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] localtion = queue.poll();
            int r = localtion[0];
            int c = localtion[1];

            for (int[] dr : DIRS) {
                int nr = r + dr[0];
                int nc  = c + dr[1];

                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                    continue;
                }

                if (rooms[nr][nc] != INF) {
                    continue;
                }

                rooms[nr][nc] = rooms[r][c] + 1;
                queue.offer(new int[] {nr, nc});
            }
        }
    }
}