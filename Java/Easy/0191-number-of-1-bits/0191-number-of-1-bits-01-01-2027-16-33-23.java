/*
Algorithm: 逐位剥离，n % 2 取二进制最后一位，n / 2 扔掉最后一位（跟 Happy Number 的 %10、/10 一样）

Example: n = 11

    11 = 1 0 1 1
               ↑ 从这里开始往左剥

Step 1. count = 0

Step 2. n > 0 就一直剥：最后一位是 1 就 count++，然后扔掉最后一位
        | n  | 二进制 | n % 2 | count | n / 2 |
        |----|--------|-------|-------|-------|
        | 11 | 1011   | 1     | 1     | 5     |
        | 5  | 101    | 1     | 2     | 2     |
        | 2  | 10     | 0     | 2     | 1     |
        | 1  | 1      | 1     | 3     | 0     |

Step 3. n = 0，返回 count = 3
        边界：n = 128 = 10000000 → 前 7 次都是 0，最后 1 次是 1 → count = 1
*/
class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while (n > 0) {
            if (n % 2 == 1) {
                count++;
            }
            n = n / 2;
        }
        return count;
    }
}