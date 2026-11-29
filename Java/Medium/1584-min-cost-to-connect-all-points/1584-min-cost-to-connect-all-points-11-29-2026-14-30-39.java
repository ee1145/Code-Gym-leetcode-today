/*
题目：Min Cost to Connect All Points
算法：最小生成树 Kruskal（排序 + 并查集）
思路：所有点两两之间都有边，费用是曼哈顿距离
      边按费用从小到大排序，依次挑：两端没连通就选，已连通就跳过
      选够 n-1 条边就结束

步骤：
1. 列出所有边 (cost, i, j)，按 cost 排序
2. 并查集初始化：parent[i] = i
3. 遍历排好序的边：
   - 两端 root 相同 → 已连通，跳过
   - 不同 → 合并，totalCost += cost，usedEdges++
   - usedEdges == n-1 → 提前结束
4. 返回 totalCost

情况 → 代码细节：
  坐标有负数 → Math.abs
  只有 1 个点 → 没有边，返回 0
  已连通的边会成环 → find 相同就跳过
  选够 n-1 条就能停 → 提前 break

复杂度：时间 O(n² log n)，空间 O(n²)
易错：j 从 i+1 开始（每对点只算一次）；合并的是 root
*/
class Solution {
    private record Edge(int cost, int a, int b) {}
    private int[] parent;

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int cost = Math.abs(points[i][0] - points[j][0])
                         + Math.abs(points[i][1] - points[j][1]);
                edges.add(new Edge(cost, i, j));
            }
        }
        edges.sort(Comparator.comparingInt(Edge::cost));

        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int totalCost = 0;
        int usedEdges = 0;
        for (Edge edge : edges) {
            int rootA = find(edge.a());
            int rootB = find(edge.b());
            if (rootA == rootB) {
                continue;
            }
            parent[rootA] = rootB;
            totalCost += edge.cost();
            usedEdges++;
            if (usedEdges == n - 1) {
                break;
            }
        }
        return totalCost;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}