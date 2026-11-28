/*
题目：Word Ladder
算法：BFS（求最短路径）
思路：每个单词是一个点，差一个字母就连一条边
      从 beginWord 一层层 BFS，第一次碰到 endWord 时的层数就是答案

步骤：
1. wordList 放进 HashSet；endWord 不在 → 返回 0
2. beginWord 入队，level = 1
3. BFS 按层处理：
   - 取出一个词，是 endWord → 返回 level
   - 每个位置试 a~z，新词在 set 里 → 入队，并从 set 删掉
   - 一层处理完 level++
4. 队列空了还没找到 → 返回 0

情况 → 代码细节：
  endWord 不在字典 → 开头直接返回 0
  同一个词不能重复访问 → 入队时从 set 删掉
  求的是单词数不是步数 → level 从 1 开始
  试完一个位置要还原 → chars[pos] = original

复杂度：时间 O(N × L² × 26)，空间 O(N × L)
易错：level 从 1 开始；换完字母要还原；用 HashSet 不是 List 查找
*/
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        words.remove(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) {
                    return level;
                }

                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == original) {
                            continue;
                        }
                        chars[pos] = ch;
                        String next = new String(chars);
                        if (words.contains(next)) {
                            words.remove(next);
                            queue.offer(next);
                        }
                    }
                    chars[pos] = original;
                }
            }
            level++;
        }
        return 0;
    }
}