/*
 * Topological Sort (Kahn BFS) — 反复上入度为 0 的课，上完后让后续课的入度 -1
 *
 * Data:
 *   graph[pre]  -> List<Integer>  上完 pre 以后解锁的课（例: graph[0] = [1, 2]）
 *   indegree[c] -> int            c 还剩几门先修课（例: indegree[3] = 2）
 *   queue       -> 入度为 0、现在就能上的课
 *   order       -> 上课顺序
 *
 * Steps:
 *   1. 建图：[course, pre] → 边 pre → course，indegree[course]++
 *   2. 所有入度为 0 的课入队
 *   3. poll → 加进 order → 邻居入度 -1 → 减到 0 就入队
 *   4. order 没填满 → 有环 → 返回空数组
 */
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // 段 1：建图 + 入度
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];

        for (int[] p : prerequisites) {
            int course = p[0];
            int pre = p[1];
            graph.get(pre).add(course);                  // 加边
            indegree[course]++;                  // 入度
        }

        // 段 2：入度为 0 的入队
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // 段 3：Kahn BFS
        int[] order = new int[numCourses];
        int index = 0;

        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order[index] = cur;                  // 记录
            index++;                  // 笔尖后移

            for (int next : graph.get(cur)) {
                indegree[next]--;              // 入度 -1
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        // 段 4：环检测
        if (index < numCourses) {
            return new int[0];
        }
        return order;
    }
}