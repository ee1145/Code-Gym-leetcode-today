/*
题目：Network Delay Time
算法：Dijkstra（单源最短路径，边权非负）
信号：从一个起点到所有点的最短时间 + 边的代价不同且 ≥ 0
思路：最小堆每次取出"当前最早收到信号的节点"
      第一次取出时，它的最短时间就确定了；再把邻居放进堆
答案：所有节点最短时间里的最大值；有节点到不了 → -1

步骤：
1. 建图：graph[u] 存 Edge(v, w)，有向，节点从 1 开始
2. 堆里放 Path(k, 0)
3. 堆不空：
   - 取出时间最小的 (node, time)
   - node 已确定 → 跳过
   - 否则确定它：visited、count++、更新 maxTime
   - 把没确定的邻居放进堆：Path(next, time + w)
4. count == n → maxTime，否则 -1

情况 → 代码细节：
  节点从 1 开始 → 数组开 n+1
  有向边 → 只建 u → v
  同一个节点可能在堆里出现多次 → 取出时已确定就跳过
  有节点到不了 → count < n → -1

复杂度：时间 O(E log E)，空间 O(V + E)
易错：堆按时间排序；时间是累加的 time + w；不能用普通 BFS
*/
class Solution {
    private record Edge(int to, int time) {}
    private record Path(int node, int time) {}

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] t : times) {
            graph.get(t[0]).add(new Edge(t[1], t[2]));
        }

        PriorityQueue<Path> heap = new PriorityQueue<>(Comparator.comparingInt(Path::time));
        heap.offer(new Path(k, 0));
        boolean[] visited = new boolean[n + 1];
        int count = 0;
        int maxTime = 0;

        while (!heap.isEmpty()) {
            Path current = heap.poll();
            int node = current.node();
            int time = current.time();

            if (visited[node]) {
                continue;
            }
            visited[node] = true;
            count++;
            maxTime = Math.max(maxTime, time);

            for (Edge edge : graph.get(node)) {
                if (!visited[edge.to()]) {
                    heap.offer(new Path(edge.to(), time + edge.time()));
                }
            }
        }

        if (count == n) {
            return maxTime;
        }
        return -1;
    }
}