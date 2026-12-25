class Solution {
    public int jump(int[] nums) {
        //Step 1: init
        int left = 0;
        int right = 0;
        int jumps = 0;
        //While loop, left right check
        while (right < nums.length - 1) {
            int farthest = 0;
            for (int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }

            left = right + 1;
            right = farthest;
            jumps++;
        }
        return jumps;
    }
}