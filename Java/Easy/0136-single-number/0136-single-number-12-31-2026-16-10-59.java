/*
Algorithm: 异或，a ^ a = 0、a ^ 0 = a，出现两次的全部消掉，剩下只出现一次的

Example: nums = [4, 1, 2, 1, 2]

    4 ^ 1 ^ 2 ^ 1 ^ 2
  = 4 ^ (1 ^ 1) ^ (2 ^ 2)
  = 4 ^ 0 ^ 0
  = 4

Step 1. result 从 0 开始（任何数 ^ 0 = 它自己）
        result = 0

Step 2. 每个数都异或进 result
        | num | result 之后            |
        |-----|------------------------|
        | 4   | 4                      |
        | 1   | 4^1                    |
        | 2   | 4^1^2                  |
        | 1   | 4^2（两个 1 消掉）       |
        | 2   | 4  （两个 2 消掉）       |

Step 3. 返回 result = 4
        边界：只有一个数 [1] → 0 ^ 1 = 1
*/
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}