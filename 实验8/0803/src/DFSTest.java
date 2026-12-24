public class DFSTest {
    private static final int INF = 0x3f3f3f3f;
    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        testDirectedDisconnected();
        testUndirectedWeighted();
        testSingleAndEmpty();

        System.out.println();
        System.out.println("测试结束：通过 " + pass + " 项，失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    // 有向无权图：A->B, A->C, B->D, C->D, C->E, D->F, E->F, 以及独立分量 G->H
    private static void testDirectedDisconnected() {
        System.out.println("=== 有向无权图（含两个非连通分量） ===");
        String[] vexs = {"A", "B", "C", "D", "E", "F", "G", "H"};
        int[][] a = {
                {0, 1, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 0, 0, 0},
                {0, 0, 0, 1, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 0}
        };
        AdjGraphClass g = new AdjGraphClass();
        g.createGraph(a, vexs, true, false);

        System.out.println("邻接表：");
        g.displayGraph();

        check("顶点数", g.vertexCount(), 8);
        check("边数", g.edgeCount(), 8);
        check("dfs(A)", g.dfs(0).toString(), "[A, C, E, F, D, B]");
        check("dfs(B)", g.dfs(1).toString(), "[B, D, F]");
        check("dfs(D)", g.dfs(3).toString(), "[D, F]");
        check("dfs(G)", g.dfs(6).toString(), "[G, H]");
        check("dfs(H)", g.dfs(7).toString(), "[H]");
        check("dfs(A) 访问数", g.dfs(0).size(), 6);
        check("dfsAll()", g.dfsAll().toString(), "[A, C, E, F, D, B, G, H]");
        check("dfsAll() 访问数", g.dfsAll().size(), 8);
        checkThrows("dfs(-1) 应报错", () -> g.dfs(-1), IndexOutOfBoundsException.class);
        checkThrows("dfs(8) 应报错", () -> g.dfs(8), IndexOutOfBoundsException.class);
    }

    // 无向网：A-B(2), A-C(5), B-C(1), B-D(4), C-D(3), D-E(6)
    private static void testUndirectedWeighted() {
        System.out.println("=== 无向带权图（无向网） ===");
        String[] vexs = {"A", "B", "C", "D", "E"};
        int[][] a = {
                {0,   2,   5,   INF, INF},
                {2,   0,   1,   4,   INF},
                {5,   1,   0,   3,   INF},
                {INF, 4,   3,   0,   6},
                {INF, INF, INF, 6,   0}
        };
        AdjGraphClass g = new AdjGraphClass();
        g.createGraph(a, vexs, false, true);

        System.out.println("邻接表：");
        g.displayGraph();

        check("顶点数", g.vertexCount(), 5);
        check("边数", g.edgeCount(), 6);
        check("dfs(A)", g.dfs(0).toString(), "[A, C, D, E, B]");
        check("dfs(C)", g.dfs(2).toString(), "[C, D, E, B, A]");
        check("dfs(E)", g.dfs(4).toString(), "[E, D, C, B, A]");
        check("dfsAll()", g.dfsAll().toString(), "[A, C, D, E, B]");

        g.deleteEdge(0, 2);
        check("删边后边数", g.edgeCount(), 5);
        check("删边后 dfs(A)", g.dfs(0).toString(), "[A, B, D, E, C]");
        check("删边后 dfs(C)", g.dfs(2).toString(), "[C, D, E, B, A]");
        check("删边后 dfsAll()", g.dfsAll().toString(), "[A, B, D, E, C]");
    }

    private static void testSingleAndEmpty() {
        System.out.println("=== 单顶点、孤立顶点与空图 ===");
        AdjGraphClass single = new AdjGraphClass();
        single.createGraph(new int[][]{{0}}, new String[]{"A"}, false, false);
        check("单顶点 dfs(0)", single.dfs(0).toString(), "[A]");
        check("单顶点 dfsAll()", single.dfsAll().toString(), "[A]");
        checkThrows("单顶点 dfs(1) 应报错", () -> single.dfs(1), IndexOutOfBoundsException.class);

        AdjGraphClass isolated = new AdjGraphClass();
        isolated.createGraph(new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}},
                new String[]{"A", "B", "C"}, false, false);
        check("全孤立图边数", isolated.edgeCount(), 0);
        check("孤立图 dfs(1)", isolated.dfs(1).toString(), "[B]");
        check("孤立图 dfsAll()", isolated.dfsAll().toString(), "[A, B, C]");

        single.clear();
        check("清空后顶点数", single.vertexCount(), 0);
        check("清空后边数", single.edgeCount(), 0);
        check("清空后 dfsAll()", single.dfsAll().toString(), "[]");
        checkThrows("清空后 dfs(0) 应报错", () -> single.dfs(0), IndexOutOfBoundsException.class);
    }

    private static void check(String name, Object actual, Object expected) {
        boolean ok = actual == null ? expected == null : actual.equals(expected);
        if (ok) {
            pass++;
            System.out.println("[OK]   " + name + " = " + actual);
        } else {
            fail++;
            System.out.println("[FAIL] " + name + "：实际 " + actual + "，期望 " + expected);
        }
    }

    private static void checkThrows(String name, Runnable action, Class<? extends Exception> expected) {
        try {
            action.run();
            fail++;
            System.out.println("[FAIL] " + name + "：未抛出异常");
        } catch (Exception e) {
            if (expected.isInstance(e)) {
                pass++;
                System.out.println("[OK]   " + name + "（" + e.getClass().getSimpleName() + "）");
            } else {
                fail++;
                System.out.println("[FAIL] " + name + "：异常类型为 " + e.getClass().getSimpleName());
            }
        }
    }
}
