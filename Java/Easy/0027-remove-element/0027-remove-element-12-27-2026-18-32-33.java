/*
Algorithm: 双指针（读写指针），i 负责读，k 负责写，好元素往左挤紧

Example: nums = [3, 2, 2, 3], val = 3

    [3, 2, 2, 3]
     ↑
    i,k

Step 1. k = 0，表示还没有放任何好元素
        k=0

Step 2. i 从 0 扫到末尾；nums[i] != val 就写到 nums[k]，k++
        | i | nums[i] | 是 val？ | 动作          | 数组         | k |
        |---|---------|---------|--------------|-------------|---|
        | 0 | 3       | 是       | 跳过          | [3,2,2,3]   | 0 |
        | 1 | 2       | 否       | nums[0]=2    | [2,2,2,3]   | 1 |
        | 2 | 2       | 否       | nums[1]=2    | [2,2,2,3]   | 2 |
        | 3 | 3       | 是       | 跳过          | [2,2,2,3]   | 2 |

Step 3. 返回 k = 2
        边界：全是 val，如 [3,3], val=3 → 一次都不写，k=0
*/
class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}