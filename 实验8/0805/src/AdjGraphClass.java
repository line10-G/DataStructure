import java.util.*;

public class AdjGraphClass {
    final int MAXV = 100;
    final int INF = 0x3f3f3f3f;
    VNode[] adjlist = new VNode[MAXV];
    int n, e;
    boolean directed;
    boolean weighted;

    public void createGraph(int[][] a, String[] vexs, boolean directed, boolean weighted) {
        int len = a.length;
        if (len > MAXV) throw new IllegalArgumentException("顶点数超过 MAXV=" + MAXV);
        if (vexs.length != len) throw new IllegalArgumentException("顶点表长度与矩阵阶数不符");
        for (int[] ints : a) {
            if (ints == null || ints.length != len)
                throw new IllegalArgumentException("邻接矩阵必须是 " + len + " 阶方阵");
        }
        if (weighted) {
            for (int i = 0; i < len; i++) {
                for (int j = 0; j < len; j++) {
                    if (a[i][j] != INF && a[i][j] < 0)
                        throw new IllegalArgumentException("Dijkstra 不支持负权边");
                }
            }
        }
        clear();
        this.directed = directed;
        this.weighted = weighted;
        this.n = len;

        int count = 0;
        int none = noEdge();
        for (int i = 0; i < n; i++) {
            VNode node = new VNode(vexs[i]);
            node.firstarc = null;
            adjlist[i] = node;
            for (int j = 0; j < n; j++) {
                if (i != j && a[i][j] != none) {
                    int w = weighted ? a[i][j] : 1;
                    count++;
                    ArcNode arc = new ArcNode(j, w);
                    arc.nextarc = node.firstarc;
                    node.firstarc = arc;
                }
            }
        }
        e = directed ? count : count / 2;
    }

    private int noEdge() {
        return weighted ? INF : 0;
    }

    public void clear() {
        n = e = 0;
        directed = false;
        weighted = false;
        adjlist = new VNode[MAXV];
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= n) throw new IndexOutOfBoundsException("顶点下标越界: " + i);
    }

    public int[] dijkstra(int start) {
        return dijkstra(start, null);
    }

    public int[] dijkstra(int start, int[] prev) {
        checkIndex(start);
        if (prev != null) {
            if (prev.length < n) throw new IllegalArgumentException("前驱数组长度不足");
            Arrays.fill(prev, -1);
        }
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        boolean[] used = new boolean[n];
        dist[start] = 0;

        for (int iter = 0; iter < n; iter++) {
            int v = -1;
            for (int i = 0; i < n; i++) {
                if (!used[i] && dist[i] < INF && (v == -1 || dist[i] < dist[v])) {
                    v = i;
                }
            }
            if (v == -1) break;
            used[v] = true;
            ArcNode arc = adjlist[v].firstarc;
            while (arc != null) {
                if (arc.weight < 0) throw new IllegalArgumentException("Dijkstra 不支持负权边");
                int w = arc.adjvex;
                long nd = (long) dist[v] + arc.weight;
                if (!used[w] && nd < dist[w]) {
                    dist[w] = (int) nd;
                    if (prev != null) prev[w] = v;
                }
                arc = arc.nextarc;
            }
        }
        return dist;
    }

    public int Dijkstra(int start, int end) {
        checkIndex(start);
        checkIndex(end);
        if (start == end) return 0;
        return dijkstra(start, null)[end];
    }
}
