/*
 * Algorithm: 贪心，max 只增不减；有一位超过 target 的是毒药，跳过；
 *            安全的里面，x、y、z 每一位都有人正好等于，就能凑出来
 *
 * Example: triplets = [[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]
 *
 *          [2,5,3]  安全  → 凑到 x
 *          [1,8,4]  8>7   → 毒药 ✗
 *          [1,7,5]  安全  → 凑到 y、z
 *
 * Step 1. found = [F, F, F]
 *
 * Step 2. 每个三元组：有一位 > target 就跳过；否则哪一位 == target 就标记
 *         三元组     安全？   found
 *         [2,5,3]    ✓        [T, F, F]
 *         [1,8,4]    ✗        [T, F, F]
 *         [1,7,5]    ✓        [T, T, T]
 *
 * Step 3. 三位都是 T 才返回 true
 *         边界：毒药的某一位就算等于 target 也不能用
 *               例: [[1,7,5],[2,8,5]], target = [2,7,5] → [2,8,5] 是毒药，x 凑不到 → false
 */
class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        // 段 1：记录 x、y、z 有没有凑到
        boolean[] found = new boolean[3];

        for (int[] t : triplets) {
            // 段 2：有一位超标就是毒药，跳过
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) {
                continue;
            }

            // 段 3：安全的，看哪一位正好等于 target
            for (int k = 0; k < 3; k++) {
                if (t[k] == target[k]) {
                    found[k] = true;
                }
            }
        }

        // 段 4：三位都凑到了吗
        return found[0] && found[1] && found[2];
    }
}