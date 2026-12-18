class Solution {
    public int maxSubArray(int[] nums) {
        int cur = nums[0];      // 袋子：从第一个格子开始
        int best = nums[0];     // 最多的时候

        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);   // 扔掉重来 or 带着继续
            best = Math.max(best, cur);               // 记住最多的时候
        }
        return best;
    }
}