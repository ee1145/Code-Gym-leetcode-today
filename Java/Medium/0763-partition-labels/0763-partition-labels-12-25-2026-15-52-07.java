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
    //last time we see
    int[] lastSeen = new int[26];
    for (int i = 0; i < s.length(); i++) {
        lastSeen[s.charAt(i) - 'a'] = i;
    }

    //step 2:
    int start = 0;
    int end = 0;
    List<Integer> result = new ArrayList<>();

    for (int i = 0; i < s.length(); i++) {
        // 1. 看到当前字母，把 end 推到它最后出现的地方（只能变远）
        end = Math.max(end, lastSeen[s.charAt(i) - 'a']);

        // 2. 走到方框尽头了吗？
        if (i == end) {
            // 3. 记下这一段的长度（闭区间）
            result.add(end - start + 1);
            // 4. 下一段从刀口右边开始
            start = end + 1;
        }
    }
    return result;
}}