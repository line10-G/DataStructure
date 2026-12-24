public class MatGraphClass {
    final static int MAXV = 100;
    int[][] edges = new int[MAXV][MAXV];
    int n, e;
    String[] vexs = new String[MAXV];
    boolean directed;

    public void createGraph(int[][] a, String[] vexs, boolean directed) {
        int len = a.length;
        if (len > MAXV) throw new IllegalArgumentException("顶点数超过 MAXV=" + MAXV);
        if (vexs.length != len) throw new IllegalArgumentException("顶点表长度与矩阵阶数不符");
        for (int[] row : a) {
            if (row == null || row.length != len)
                throw new IllegalArgumentException("邻接矩阵必须是 " + len + " 阶方阵");
        }
        clear();
        this.directed = directed;
        this.n = len;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && a[i][j] != 0) {
                    edges[i][j] = 1;
                    count++;
                }
            }
        }
        e = directed ? count : count / 2;
        System.arraycopy(vexs, 0, this.vexs, 0, n);
    }

    public void clear() {
        edges = new int[MAXV][MAXV];
        vexs = new String[MAXV];
        n = e = 0;
    }

    public int locateVex(String v) {
        if (v == null) return -1;
        for (int i = 0; i < n; i++) {
            if (v.equals(vexs[i])) return i;
        }
        return -1;
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= n) throw new IndexOutOfBoundsException("顶点下标越界: " + i);
    }

    private boolean hasEdge(int i, int j) {
        return i != j && edges[i][j] != 0;
    }

    public void InsertArc(int v, int w) {
        checkIndex(v);
        checkIndex(w);
        if (v == w) throw new IllegalArgumentException("不支持自环");
        if (hasEdge(v, w)) throw new IllegalArgumentException("边已存在: " + v + "->" + w);
        edges[v][w] = 1;
        if (!directed) edges[w][v] = 1;
        e++;
    }

    public void DeleteArc(int v, int w) {
        checkIndex(v);
        checkIndex(w);
        if (!hasEdge(v, w)) throw new IllegalArgumentException("该边不存在: " + v + "->" + w);
        edges[v][w] = 0;
        if (!directed) edges[w][v] = 0;
        e--;
    }

    public void InsertArc(String v, String w) {
        int i = locateVex(v);
        int j = locateVex(w);
        if (i < 0 || j < 0) throw new IllegalArgumentException("顶点不存在");
        InsertArc(i, j);
    }

    public void DeleteArc(String v, String w) {
        int i = locateVex(v);
        int j = locateVex(w);
        if (i < 0 || j < 0) throw new IllegalArgumentException("顶点不存在");
        DeleteArc(i, j);
    }

    public void displayGraph() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3d", edges[i][j]);
            }
            System.out.println();
        }
    }

    public int vertexCount() {
        return n;
    }

    public int edgeCount() {
        return e;
    }
}
