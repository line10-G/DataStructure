import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class MatGraphClass implements GraphADT {
    final static int MAXV = 100;
    final static int INF = 0x3f3f3f3f;
    int[][] edges = new int[MAXV][MAXV];
    int n, e;
    String[] vexs = new String[MAXV];
    boolean directed;
    boolean weighted;

    @Override
    public void createGraph(int[][] a, String[] vexs, boolean directed, boolean weighted) {
        int len = a.length;
        if (len > MAXV) throw new IllegalArgumentException("顶点数超过 MAXV=" + MAXV);
        if (vexs.length != len) throw new IllegalArgumentException("顶点表长度与矩阵阶数不符");
        for (int[] ints : a) {
            if (ints == null || ints.length != len)
                throw new IllegalArgumentException("邻接矩阵必须是 " + len + " 阶方阵");
        }
        this.directed = directed;
        this.weighted = weighted;
        this.n = len;

        int count = 0;
        int none = noEdge();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && a[i][j] != none) count++;
            }
        }
        e = directed ? count : count / 2;

        for (int i = 0; i < n; i++) System.arraycopy(a[i], 0, edges[i], 0, n);
        System.arraycopy(vexs, 0, this.vexs, 0, n);
    }

    @Override
    public void displayGraph() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (edges[i][j] == INF) System.out.printf("%5s", "∞");
                else System.out.printf("%5d", edges[i][j]);
            }
            System.out.println();
        }
    }

    private int noEdge() {
        return weighted ? INF : 0;
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= n) throw new IndexOutOfBoundsException("顶点下标越界: " + i);
    }

    private boolean hasEdge(int i, int j) {
        return i != j && edges[i][j] != noEdge();
    }

    @Override
    public int vertexCount() {
        return n;
    }

    @Override
    public int edgeCount() {
        return e;
    }

    @Override
    public int locateVex(String v) {
        int loc = -1;
        for (int i = 0; i < n; i++) {
            if (v.equals(vexs[i])) {
                loc = i;
                break;
            }
        }
        return loc;
    }

    @Override
    public String getVex(int i) {
        checkIndex(i);
        return vexs[i];
    }

    @Override
    public void setVex(int i, String v) {
        checkIndex(i);
        vexs[i] = v;
    }

    @Override
    public boolean existEdge(int i, int j) {
        checkIndex(i);
        checkIndex(j);
        return hasEdge(i, j);
    }

    @Override
    public int weight(int i, int j) {
        checkIndex(i);
        checkIndex(j);
        if (!weighted) throw new UnsupportedOperationException("无权图没有权值");
        return edges[i][j];
    }

    @Override
    public int degree(int i) {
        checkIndex(i);
        if (directed) return inDegree(i) + outDegree(i);
        int count = 0;
        for (int j = 0; j < n; j++) if (hasEdge(i, j)) count++;
        return count;
    }

    @Override
    public int inDegree(int i) {
        checkIndex(i);
        if (!directed) throw new IllegalArgumentException("无向图没有入度");
        int count = 0;
        for (int j = 0; j < n; j++) if (hasEdge(j, i)) count++;
        return count;
    }

    @Override
    public int outDegree(int i) {
        checkIndex(i);
        if (!directed) throw new IllegalArgumentException("无向图没有出度");
        int count = 0;
        for (int j = 0; j < n; j++) if (hasEdge(i, j)) count++;
        return count;
    }

    @Override
    public int firstAdjVex(int i) {
        checkIndex(i);
        for (int j = 0; j < n; j++) {
            if (hasEdge(i, j)) return j;
        }
        return -1;
    }

    @Override
    public int nextAdjVex(int i, int w) {
        checkIndex(i);
        if (w < -1 || w >= n) throw new IndexOutOfBoundsException("邻接点下标越界: " + w);
        for (int j = w + 1; j < n; j++) {
            if (hasEdge(i, j)) return j;
        }
        return -1;
    }

    @Override
    public void insertEdge(int i, int j, int w) {
        checkIndex(i);
        checkIndex(j);
        if (i == j) throw new IllegalArgumentException("不支持自环");
        if (hasEdge(i, j)) throw new IllegalArgumentException("边已存在: " + i + "->" + j);
        if (!weighted) w = 1;
        else if (w == INF) throw new IllegalArgumentException("权值不能为 INF");
        edges[i][j] = w;
        if (!directed) edges[j][i] = w;
        e++;
    }

    @Override
    public void deleteEdge(int i, int j) {
        checkIndex(i);
        checkIndex(j);
        if (!hasEdge(i, j)) throw new IllegalArgumentException("该边不存在");
        edges[i][j] = noEdge();
        if (!directed) edges[j][i] = noEdge();
        e--;
    }

    @Override
    public int insertVex(String v) {
        if (n >= MAXV) throw new IllegalArgumentException("图已满，MAXV=" + MAXV);
        int pos = n;
        vexs[pos] = v;
        int none = noEdge();
        for (int j = 0; j < n; j++) {
            edges[pos][j] = none;
            edges[j][pos] = none;
        }
        edges[pos][pos] = 0;   // 新顶点是孤立点，对角线为 0
        n++;
        return pos;
    }

    @Override
    public void deleteVex(int loc) {
        checkIndex(loc);
        int count = directed ? inDegree(loc) + outDegree(loc) : degree(loc);
        for (int i = loc; i < n - 1; i++) vexs[i] = vexs[i + 1];
        for (int i = loc; i < n - 1; i++) System.arraycopy(edges[i + 1], 0, edges[i], 0, n);
        for (int j = loc; j < n - 1; j++)
            for (int i = 0; i < n - 1; i++) edges[i][j] = edges[i][j + 1];
        e -= count;
        n--;
    }

    @Override
    public void clear() {
        n = e = 0;
        edges = new int[MAXV][MAXV];
        vexs = new String[MAXV];
    }

    @Override
    public List<String> dfs(int start) {
        checkIndex(start);
        List<String> list = new ArrayList<>();
        boolean[] visited = new boolean[n];
        dfsCore(start, visited, list);
        return list;
    }

    public List<String> dfsAll() {
        List<String> order = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++)
            if (!visited[i]) dfsCore(i, visited, order);
        return order;
    }

    private void dfsCore(int v, boolean[] visited, List<String> order) {
        visited[v] = true;
        order.add(vexs[v]);
        for (int j = 0; j < n; j++) {
            if (hasEdge(v, j) && !visited[j]) dfsCore(j, visited, order);
        }
    }

    @Override
    public List<String> bfs(int start) {
        checkIndex(start);
        List<String> list = new ArrayList<>();
        boolean[] visited = new boolean[n];
        bfsCore(start, visited, list);
        return list;
    }

    @Override
    public List<String> bfsAll() {
        List<String> list = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i]) bfsCore(i, visited, list);
        }
        return list;
    }

    private void bfsCore(int start, boolean[] visited, List<String> list) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;
        list.add(vexs[start]);
        while (!queue.isEmpty()) {
            int index = queue.poll();
            for (int j = 0; j < n; j++) {
                if (hasEdge(index, j) && !visited[j]) {
                    visited[j] = true;
                    queue.add(j);
                    list.add(vexs[j]);
                }
            }
        }
    }
}
