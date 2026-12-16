/*
 * Algorithm: Kahn 拓扑排序 (BFS)，每次只上"先修已清零"的课
 *
 * Example: numCourses = 4
 *          prerequisites = [[1,0],[2,0],[3,1],[3,2]]    // [a,b] 表示 b -> a
 *
 *              0
 *            /   \
 *           v     v
 *           1     2
 *            \   /
 *             v v
 *              3
 *
 * Step 1. 建图 + 入度：每条 [a,b]，graph[b] 加入 a，indegree[a]++
 *         graph:    0->[1,2]   1->[3]   2->[3]   3->[]
 *         indegree: [0,1,1,2]
 *
 * Step 2. 入度为 0 的课入队
 *         queue: [0]
 *
 * Step 3. 出队 -> 记进 order -> 后续课入度减 1 -> 变 0 就入队
 *         出队   order        indegree     queue
 *          0     [0]          [0,0,0,2]    [1,2]
 *          1     [0,1]        [0,0,0,1]    [2]
 *          2     [0,1,2]      [0,0,0,0]    [3]
 *          3     [0,1,2,3]    [0,0,0,0]    []
 *
 * Step 4. count == 4，返回 order
 *         有环时 count < numCourses，返回 []
 *         例: [[1,0],[0,1]]，0 <-> 1，queue 一开始就是空的，count = 0
 */
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // 1. 建图 + 入度（[a, b] 是 b -> a）
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int pre = pair[1];
            graph.get(pre).add(course);
            indegree[course]++;
        }
        
        // 2. 入度为 0 的课入队
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // 3. BFS
        int[] result = new int[numCourses];
        int count = 0;
        while (!queue.isEmpty()) {
            int pre = queue.poll();
            result[count] = pre;
            count++;

            for (int next : graph.get(pre)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        // 4. 判环
        if (count < numCourses) {
            return new int[0];
        }
        return result;
    }
}