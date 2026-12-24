public class AdjGraphTest {
    private static final int INF = 0x3f3f3f3f;
    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        testUndirectedNetwork();

        System.out.println();
        System.out.println("测试结束：通过 " + pass + " 项，失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    // 无向网：A-B(2), A-C(5), B-C(1), B-D(4), C-D(3), D-E(6)
    private static void testUndirectedNetwork() {
        System.out.println("=== 无向带权值的图（无向网） ===");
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

        System.out.println("顶点数 n=" + g.vertexCount() + "，边数 e=" + g.edgeCount());
        System.out.println("邻接表：");
        g.displayGraph();

        check("顶点数", g.vertexCount(), 5);
        check("边数", g.edgeCount(), 6);
        check("getVex(2)", g.getVex(2), "C");
        check("locateVex(C)", g.locateVex("C"), 2);
        check("locateVex(Z)", g.locateVex("Z"), -1);

        check("A 的度", g.degree(0), 2);
        check("B 的度", g.degree(1), 3);
        check("C 的度", g.degree(2), 3);
        check("D 的度", g.degree(3), 3);
        check("E 的度", g.degree(4), 1);
        checkThrows("无向图求入度应报错", () -> g.inDegree(0), IllegalArgumentException.class);
        checkThrows("无向图求出度应报错", () -> g.outDegree(0), IllegalArgumentException.class);

        check("A-B 存在", g.existEdge(0, 1), true);
        check("B-A 存在", g.existEdge(1, 0), true);
        check("A-D 不存在", g.existEdge(0, 3), false);
        check("A-E 不存在", g.existEdge(0, 4), false);
        check("weight(A,B)", g.weight(0, 1), 2);
        check("weight(B,A)", g.weight(1, 0), 2);
        check("weight(A,C)", g.weight(0, 2), 5);
        check("weight(B,D)", g.weight(1, 3), 4);
        check("weight(C,D)", g.weight(2, 3), 3);
        check("weight(D,E)", g.weight(3, 4), 6);
        check("weight(A,D)=INF", g.weight(0, 3), INF);

        check("firstAdjVex(A)", g.firstAdjVex(0), 2);
        check("nextAdjVex(A,C)", g.nextAdjVex(0, 2), 1);
        check("nextAdjVex(A,B)", g.nextAdjVex(0, 1), -1);
        check("firstAdjVex(E)", g.firstAdjVex(4), 3);
        check("nextAdjVex(E,D)", g.nextAdjVex(4, 3), -1);
        check("nextAdjVex(A,E) 非邻接点", g.nextAdjVex(0, 4), -1);

        check("dfs(A)", g.dfs(0).toString(), "[A, C, D, E, B]");
        check("bfs(A)", g.bfs(0).toString(), "[A, C, B, D, E]");
        check("dfsAll()", g.dfsAll().toString(), "[A, C, D, E, B]");
        check("dfs(E)", g.dfs(4).toString(), "[E, D, C, B, A]");
        check("bfs(E)", g.bfs(4).toString(), "[E, D, C, B, A]");

        g.setVex(4, "T");
        check("setVex 修改顶点值", g.getVex(4), "T");
        g.setVex(4, "E");

        // 插入边 A-D(7)
        g.insertEdge(0, 3, 7);
        check("插入边后边数", g.edgeCount(), 7);
        check("A-D 存在", g.existEdge(0, 3), true);
        check("D-A 存在", g.existEdge(3, 0), true);
        check("weight(A,D)", g.weight(0, 3), 7);
        check("weight(D,A)", g.weight(3, 0), 7);
        check("插入边后 A 的度", g.degree(0), 3);
        check("插入边后 D 的度", g.degree(3), 4);
        checkThrows("重复插入 A-D 应报错", () -> g.insertEdge(0, 3, 9), IllegalArgumentException.class);
        checkThrows("重复插入 D-A 应报错", () -> g.insertEdge(3, 0, 9), IllegalArgumentException.class);
        checkThrows("插入自环应报错", () -> g.insertEdge(2, 2, 1), IllegalArgumentException.class);

        // 删除边 A-D
        g.deleteEdge(0, 3);
        check("删除边后边数", g.edgeCount(), 6);
        check("A-D 不存在", g.existEdge(0, 3), false);
        check("D-A 不存在", g.existEdge(3, 0), false);
        check("A-D 权值为 INF", g.weight(0, 3), INF);
        check("删除边后 A 的度", g.degree(0), 2);
        check("删除边后 D 的度", g.degree(3), 3);
        checkThrows("删除不存在的边应报错", () -> g.deleteEdge(0, 4), IllegalArgumentException.class);

        // 插入孤立顶点 F
        int pos = g.insertVex("F");
        check("insertVex 返回下标", pos, 5);
        check("插顶点后顶点数", g.vertexCount(), 6);
        check("插顶点后边数不变", g.edgeCount(), 6);
        check("孤立点 F 的度", g.degree(5), 0);
        check("getVex(5)", g.getVex(5), "F");
        check("locateVex(F)", g.locateVex("F"), 5);
        check("孤立点 F 的 firstAdjVex", g.firstAdjVex(5), -1);
        check("孤立点 F 的 dfs", g.dfs(5).toString(), "[F]");
        check("插孤立点后 dfsAll()", g.dfsAll().toString(), "[A, C, D, E, B, F]");

        // 给孤立点 F 连边 F-E(8)
        g.insertEdge(5, 4, 8);
        check("F-E 插入后边数", g.edgeCount(), 7);
        check("F-E 存在", g.existEdge(5, 4), true);
        check("E-F 存在", g.existEdge(4, 5), true);
        check("weight(F,E)", g.weight(5, 4), 8);
        check("weight(E,F)", g.weight(4, 5), 8);
        check("F 的度", g.degree(5), 1);
        check("E 的度", g.degree(4), 2);
        check("dfs(E) 含 F", g.dfs(4).toString(), "[E, F, D, C, B, A]");
        check("bfs(E) 含 F", g.bfs(4).toString(), "[E, F, D, C, B, A]");

        // 删除顶点 B（下标 1）：关联 A-B、B-C、B-D 共 3 条边
        g.deleteVex(1);
        check("删 B 后顶点数", g.vertexCount(), 5);
        check("删 B 后边数", g.edgeCount(), 4);
        check("删 B 后顶点表", g.getVex(0) + g.getVex(1) + g.getVex(2) + g.getVex(3) + g.getVex(4), "ACDEF");
        check("locateVex(B)", g.locateVex("B"), -1);
        check("locateVex(C)", g.locateVex("C"), 1);
        check("删 B 后 A 的度", g.degree(0), 1);
        check("删 B 后 C 的度", g.degree(1), 2);
        check("删 B 后 D 的度", g.degree(2), 2);
        check("删 B 后 E 的度", g.degree(3), 2);
        check("删 B 后 F 的度", g.degree(4), 1);
        check("A-C 保留", g.existEdge(0, 1), true);
        check("C-A 保留", g.existEdge(1, 0), true);
        check("weight(A,C)", g.weight(0, 1), 5);
        check("weight(C,D)", g.weight(1, 2), 3);
        check("weight(D,E)", g.weight(2, 3), 6);
        check("weight(E,F)", g.weight(3, 4), 8);
        check("A-F 不存在", g.existEdge(0, 4), false);
        check("删 B 后 firstAdjVex(A)", g.firstAdjVex(0), 1);
        check("删 B 后 firstAdjVex(F)", g.firstAdjVex(4), 3);
        check("删 B 后 dfs(A)", g.dfs(0).toString(), "[A, C, D, E, F]");
        check("删 B 后 bfs(A)", g.bfs(0).toString(), "[A, C, D, E, F]");
        check("删 B 后 dfsAll()", g.dfsAll().toString(), "[A, C, D, E, F]");

        g.clear();
        check("清空后顶点数", g.vertexCount(), 0);
        check("清空后边数", g.edgeCount(), 0);
        check("清空后 dfsAll()", g.dfsAll().toString(), "[]");
        checkThrows("清空后 getVex(0) 应报错", () -> g.getVex(0), IndexOutOfBoundsException.class);
        checkThrows("清空后访问顶点应报错", () -> g.dfs(0), IndexOutOfBoundsException.class);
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
