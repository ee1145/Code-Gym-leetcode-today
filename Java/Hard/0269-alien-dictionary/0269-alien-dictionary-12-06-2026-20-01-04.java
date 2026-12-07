/*
 * Topological Sort (Kahn BFS) — 相邻单词第一个不同的字母 = 一条边，再做拓扑排序
 *
 * Data:
 *   graph[c]    -> Set<Character>  c 后面的字母（Set 去重，例: t -> {f}）
 *   indegree[c] -> Integer         指向 c 的边数（例: w=0, e=1）
 *   queue       -> 入度为 0 的字母
 *   order       -> StringBuilder，拼结果
 *
 * Steps:
 *   1. 所有出现过的字母都放进 graph 和 indegree（入度 0）
 *   2. 比较相邻单词：前缀非法 → return ""
 *   3. 找第一个不同的字母：新边才加边、入度+1；然后 break
 *   4. Kahn：入度 0 入队 → poll 拼进 order → 邻居入度-1，减到 0 入队
 *   5. order 长度 < 字母数 → 有环 → return ""
 */
class Solution {
    public String alienOrder(String[] words) {
        Map<Character, Set<Character>> graph = new HashMap<>();
        Map<Character, Integer> indegree = new HashMap<>();

        // 段 1：收集所有字母
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                graph.putIfAbsent(ch, new HashSet<>());
                indegree.putIfAbsent(ch, 0);
            }
        }

        // 段 2：比较相邻单词，建边
        for (int i = 0; i < words.length - 1; i++) {
            String first = words[i];
            String second = words[i + 1];

            if (first.length() > second.length() && first.startsWith(second)) {
                return "";
            }

            int minLen = Math.min(first.length(), second.length());
            for (int j = 0; j < minLen; j++) {
                char from = first.charAt(j);
                char to = second.charAt(j);
                if (from != to) {
                    if (!graph.get(from).contains(to)) {
                        graph.get(from).add(to);
                        indegree.put(to, indegree.get(to) + 1);
                    }
                    break;
                }
            }
        }

        // 段 3：入度为 0 的字母入队
        Queue<Character> queue = new ArrayDeque<>();
        for (char ch : indegree.keySet()) {
            if (indegree.get(ch) == 0) {
                queue.offer(ch);
            }
        }

        // 段 4：Kahn BFS
        StringBuilder order = new StringBuilder();
        while (!queue.isEmpty()) {
            char cur = queue.poll();
            order.append(cur);

            for (char next : graph.get(cur)) {
                indegree.put(next, indegree.get(next) - 1);
                if (indegree.get(next) == 0) {
                    queue.offer(next);
                }
            }
        }

        // 段 5：环检测
        if (order.length() < indegree.size()) {
            return "";
        }
        return order.toString();
    }
}