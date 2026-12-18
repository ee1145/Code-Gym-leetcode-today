/*
 * Algorithm: Kruskal 最小生成树，边按费用从小到大挑，不成环就选，选够 n-1 条就停
 *
 * Example: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 *                    A     B     C      D     E
 *           y
 *          10 │        C
 *             │        │9
 *           2 │    B───3───D
 *             │   4╱        ╲4
 *           0 │ A            E
 *             └──────────────── x
 *
 * Step 1. 算出所有点对的边 (u, v, cost)，cost = 曼哈顿距离，j 从 i+1 开始
 *
 * Step 2. 边按 cost 从小到大排序
 *         B-D 3, A-B 4, D-E 4, A-D 7, A-E 7, B-E 7, B-C 9, C-D 10, A-C 13, C-E 14
 *
 * Step 3. 并查集初始化：parent[i] = i
 *
 * Step 4. 依次看每条边：union 成功 → 加 cost；选够 n-1 条就 break
 *         边       union     连通块               total  used
 *         B-D 3    成功      {B,D}                3      1
 *         A-B 4    成功      {A,B,D}              7      2
 *         D-E 4    成功      {A,B,D,E}            11     3
 *         A-D 7    失败 跳过（会成环）
 *         A-E 7    失败 跳过
 *         B-E 7    失败 跳过
 *         B-C 9    成功      {A,B,C,D,E}          20     4  → break
 *         边界：只有 1 个点时没有边，total = 0
 *               例: [[0,0]] → 0
 */
class Solution {
    private record Edge(int u, int v, int cost) {}
    private int[] parent;

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
    
        // 段 1：建所有边
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int cost = Math.abs(points[i][0] - points[j][0]) +
                            Math.abs(points[i][1] - points[j][1]);
                edges.add(new Edge(i, j, cost));
            }
        }

        // 段 2：按费用排序
        edges.sort(Comparator.comparingInt(Edge::cost));

        // 段 3：并查集初始化
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 段 4：Kruskal
        int total = 0;
        int used = 0;
        for (Edge e : edges) {
            if (union(e.u(), e.v())) {
                total += e.cost();
                used++;
                if (used == n - 1) {
                    break;
                }
            }
        }
        return total;
    }

    // 段 5：并查集
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        parent[rootA] = rootB;
        return true;
  }
}