/*
 * Algorithm: 贪心（方框往右推），一段必须延伸到段内每个字母的最后位置，走到段尾就切
 *
 * Example: s = "ababcbacadefegdehijhklij"
 *
 *          ababcbaca | defegde | hijhklij
 *              9          7          8
 *
 * Step 1. last[c] = 字母 c 最后出现的下标
 *         a:8  b:5  c:7  d:14  e:15  ...
 *
 * Step 2. start = 0, end = 0；遍历 i：end = max(end, last[s[i]])
 *         i == end → 切一段：长度 end - start + 1，start = i + 1
 *         切点   段          长度
 *         8      [0, 8]      9
 *         15     [9, 15]     7
 *         23     [16, 23]    8
 *
 * Step 3. 返回每段长度
 *         边界：某个字母出现在首尾，整串只能一段
 *               例: "eccbbbbdec" → [10]
 */
class Solution {
    public List<Integer> partitionLabels(String s) {
        // 段 1：每个字母最后出现在哪
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        // 段 2：方框往右推，走到 end 就切
        List<Integer> result = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }

        // 段 3：返回
        return result;
    }
}