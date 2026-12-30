/*
 * Algorithm: 模拟，四面墙 top/bottom/left/right 往里收；
 *            按 上→ 右↓ 下← 左↑ 走，每走完一条边就收一面墙
 *
 * Example: matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
 *
 *          → → → →
 *          1  2  3  4
 *          5  6→ 7  8 ↓
 *          9  10 11 12
 *          ← ← ←
 *
 * Step 1. top = 0, bottom = m-1, left = 0, right = n-1
 *
 * Step 2. 墙没交错就一直转圈：
 *         上→ top++；右↓ right--；
 *         (top<=bottom 才走) 下← bottom--；(left<=right 才走) 左↑ left++
 *         圈    上        右      下          左     剩下 (t,b,l,r)
 *         1     1 2 3 4   8 12    11 10 9     5      (1,1,1,2)
 *         2     6 7       —       跳过        —      结束
 *
 * Step 3. 返回结果
 *         边界：只剩一行时，"下←"必须跳过，否则会重复
 *               例: 第 2 圈只剩 [6,7]，不检查会再加一次 7 6
 */
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // 上：从左到右
            for (int j = left; j <= right; j++) {
                result.add(matrix[top][j]);
            }
            top++;

            // 右：从上到下
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            // 下：从右到左
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result.add(matrix[bottom][j]);
                }
                bottom--;
            }

            // 左：从下到上
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;
    }
}