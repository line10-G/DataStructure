public class MatGraphTest {
    private static final int INF = 0x3f3f3f3f;
    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        testDirectedNetwork();

        System.out.println();
        System.out.println("测试结束：通过 " + pass + " 项，失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    // 有向网：A->B(2), A->C(5), B->C(1), B->D(4), C->D(3)
    private static void testDirectedNetwork() {
        System.out.println("=== 有向带权值的图 ===");
        String[] vexs = {"A", "B", "C", "D"};
        int[][] a = {
                {0,   2,   5,   INF},
                {INF, 0,   1,   4},
                {INF, INF, 0,   3},
                {INF, INF, INF, 0}
        };
        MatGraphClass g = new MatGraphClass();
        g.createGraph(a, vexs, true, true);

        System.out.println("顶点数 n=" + g.vertexCount() + "，边数 e=" + g.edgeCount());
        System.out.println("邻接矩阵：");
        g.displayGraph();

        check("顶点数", g.vertexCount(), 4);
        check("边数", g.edgeCount(), 5);
        check("getVex(2)", g.getVex(2), "C");
        check("locateVex(C)", g.locateVex("C"), 2);
        check("locateVex(Z)", g.locateVex("Z"), -1);

        check("A 的出度", g.outDegree(0), 2);
        check("A 的入度", g.inDegree(0), 0);
        check("A 的度", g.degree(0), 2);
        check("B 的出度", g.outDegree(1), 2);
        check("B 的入度", g.inDegree(1), 1);
        check("B 的度", g.degree(1), 3);
        check("C 的入度", g.inDegree(2), 2);
        check("D 的度", g.degree(3), 2);

        check("A->B 存在", g.existEdge(0, 1), true);
        check("B->A 不存在", g.existEdge(1, 0), false);
        check("A->D 不存在", g.existEdge(0, 3), false);
        check("weight(A,B)", g.weight(0, 1), 2);
        check("weight(A,D)=INF", g.weight(0, 3), INF);

        check("firstAdjVex(A)", g.firstAdjVex(0), 1);
        check("nextAdjVex(A,B)", g.nextAdjVex(0, 1), 2);
        check("nextAdjVex(A,C)", g.nextAdjVex(0, 2), -1);
        check("firstAdjVex(D)", g.firstAdjVex(3), -1);

        check("dfs(A)", g.dfs(0).toString(), "[A, B, C, D]");
        check("bfs(A)", g.bfs(0).toString(), "[A, B, C, D]");
        check("dfsAll()", g.dfsAll().toString(), "[A, B, C, D]");

        g.setVex(3, "T");
        check("setVex 修改顶点值", g.getVex(3), "T");
        g.setVex(3, "D");

        // 插入边 D->A(6)
        g.insertEdge(3, 0, 6);
        check("插入边后边数", g.edgeCount(), 6);
        check("weight(D,A)", g.weight(3, 0), 6);
        check("插入边后 D 的出度", g.outDegree(3), 1);
        check("插入边后 D 的度", g.degree(3), 3);
        check("插入边后 A 的入度", g.inDegree(0), 1);
        checkThrows("重复插入 A->B 应报错", () -> g.insertEdge(0, 1, 9), IllegalArgumentException.class);

        // 删除边 C->D
        g.deleteEdge(2, 3);
        check("删除边后边数", g.edgeCount(), 5);
        check("C->D 不存在", g.existEdge(2, 3), false);
        check("C->D 权值为 INF", g.weight(2, 3), INF);
        check("删除边后 C 的出度", g.outDegree(2), 0);

        // 删除顶点 B（下标 1）：关联 A->B、B->C、B->D 共 3 条边
        g.deleteVex(1);
        check("删 B 后顶点数", g.vertexCount(), 3);
        check("删 B 后边数", g.edgeCount(), 2);
        check("删 B 后顶点表", g.getVex(0) + g.getVex(1) + g.getVex(2), "ACD");
        check("A->C 保留", g.existEdge(0, 1), true);
        check("weight(A,C)", g.weight(0, 1), 5);
        check("D->A 保留", g.existEdge(2, 0), true);
        check("weight(D,A)", g.weight(2, 0), 6);
        check("A->D 不存在", g.existEdge(0, 2), false);
        check("删 B 后 A 的度", g.degree(0), 2);
        check("删 B 后 dfs(A)", g.dfs(0).toString(), "[A, C]");
        check("删 B 后 dfsAll()", g.dfsAll().toString(), "[A, C, D]");
        check("删 B 后 bfs(A)", g.bfs(0).toString(), "[A, C]");

        // 插入孤立顶点 E
        int pos = g.insertVex("E");
        check("insertVex 返回下标", pos, 3);
        check("插顶点后顶点数", g.vertexCount(), 4);
        check("插顶点后边数不变", g.edgeCount(), 2);
        check("孤立点 E 的度", g.degree(3), 0);
        check("插顶点后 dfsAll()", g.dfsAll().toString(), "[A, C, D, E]");

        g.clear();
        check("清空后顶点数", g.vertexCount(), 0);
        check("清空后边数", g.edgeCount(), 0);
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
