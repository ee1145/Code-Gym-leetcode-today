/*
 * Algorithm: 贪心 + 计数，手里最小的牌一定是某组的开头，从它开始凑连续的一组
 *
 * Example: hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
 *
 *          排序后: 1 2 2 3 3 4 6 7 8
 *          计数:   牌   1 2 3 4 6 7 8
 *                  张数 1 2 2 1 1 1 1
 *
 * Step 1. 牌数不能被 groupSize 整除 → 直接 false
 *
 * Step 2. 排序，HashMap 记每种牌的张数
 *
 * Step 3. 从小到大看每张牌：张数为 0 跳过；否则凑 card ~ card+groupSize-1，每种减 1
 *         牌    动作          计数(1 2 3 4 6 7 8)
 *         1     凑[1,2,3]     0 1 1 1 1 1 1
 *         2     凑[2,3,4]     0 0 0 0 1 1 1
 *         2~4   已用完，跳过
 *         6     凑[6,7,8]     0 0 0 0 0 0 0
 *
 * Step 4. 全部凑完 → true
 *         边界：凑的时候缺牌 → false
 *               例: [1,1,2,2,3,4], 3 → 第二组 [1,2,?] 缺 3 → false
 */
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        // 段 1：不能整除就分不了
        if (hand.length % groupSize != 0) {
            return false;
        }

        // 段 2：排序 + 计数
        Arrays.sort(hand);
        Map<Integer, Integer> count = new HashMap<>();
        for (int card : hand) {
            count.put(card, count.getOrDefault(card, 0) + 1);
        }

        // 段 3：从最小的开始凑组
        for (int card : hand) {
            if (count.get(card) == 0) {
                continue;
            }
            for (int k = 0; k < groupSize; k++) {
                int need = card + k;
                if (count.getOrDefault(need, 0) == 0) {
                    return false;
                }
                count.put(need, count.get(need) - 1);
            }
        }

        // 段 4：全部凑完
        return true;
    }
}