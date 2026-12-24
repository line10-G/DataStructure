public class MatGraphTest {
    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        testUndirected();
        testDirected();
        testClear();

        System.out.println();
        System.out.println("测试结束：通过 " + pass + " 项，失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    // 无向图：A-B, B-C, C-D
    private static void testUndirected() {
        System.out.println("=== 无向图 InsertArc / DeleteArc ===");
        String[] vexs = {"A", "B", "C", "D"};
        int[][] a = {
                {0, 1, 0, 0},
                {1, 0, 1, 0},
                {0, 1, 0, 1},
                {0, 0, 1, 0}
        };
        MatGraphClass g = new MatGraphClass();
        g.createGraph(a, vexs, false);

        check("顶点数", g.vertexCount(), 4);
        check("边数", g.edgeCount(), 3);
        check("locateVex(A)", g.locateVex("A"), 0);
        check("locateVex(D)", g.locateVex("D"), 3);
        check("locateVex(Z)", g.locateVex("Z"), -1);
        System.out.println("初始邻接矩阵：");
        g.displayGraph();

        g.InsertArc("A", "D");
        check("按顶点名插入 A-D 后边数", g.edgeCount(), 4);
        check("edges[A][D]", g.edges[0][3], 1);
        check("edges[D][A]", g.edges[3][0], 1);

        g.InsertArc(0, 2);
        check("按下标插入 A-C 后边数", g.edgeCount(), 5);
        check("edges[A][C]", g.edges[0][2], 1);
        check("edges[C][A]", g.edges[2][0], 1);

        checkThrows("重复插入 A-D 应报错", () -> g.InsertArc("A", "D"), IllegalArgumentException.class);
        checkThrows("重复插入 D-A 应报错", () -> g.InsertArc("D", "A"), IllegalArgumentException.class);
        checkThrows("插入自环应报错", () -> g.InsertArc("B", "B"), IllegalArgumentException.class);
        checkThrows("顶点不存在应报错", () -> g.InsertArc("A", "Z"), IllegalArgumentException.class);
        checkThrows("下标越界应报错", () -> g.InsertArc(0, 4), IndexOutOfBoundsException.class);
        checkThrows("负下标应报错", () -> g.InsertArc(-1, 0), IndexOutOfBoundsException.class);

        g.DeleteArc("A", "D");
        check("按顶点名删除 A-D 后边数", g.edgeCount(), 4);
        check("edges[A][D] 清零", g.edges[0][3], 0);
        check("edges[D][A] 清零", g.edges[3][0], 0);

        g.DeleteArc(2, 0);
        check("按下标删除 C-A 后边数", g.edgeCount(), 3);
        check("edges[A][C] 清零", g.edges[0][2], 0);
        check("edges[C][A] 清零", g.edges[2][0], 0);

        checkThrows("删除已删边应报错", () -> g.DeleteArc("A", "D"), IllegalArgumentException.class);
        checkThrows("删除不存在的边应报错", () -> g.DeleteArc("A", "C"), IllegalArgumentException.class);
        checkThrows("删除时顶点不存在应报错", () -> g.DeleteArc("Z", "A"), IllegalArgumentException.class);
        checkThrows("删除时下标越界应报错", () -> g.DeleteArc(4, 0), IndexOutOfBoundsException.class);

        System.out.println("恢复后的邻接矩阵：");
        g.displayGraph();
        check("恢复后边数", g.edgeCount(), 3);
    }

    // 有向图：A->B, B->C, C->D
    private static void testDirected() {
        System.out.println("=== 有向图 InsertArc / DeleteArc ===");
        String[] vexs = {"A", "B", "C", "D"};
        int[][] a = {
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1},
                {0, 0, 0, 0}
        };
        MatGraphClass g = new MatGraphClass();
        g.createGraph(a, vexs, true);

        check("顶点数", g.vertexCount(), 4);
        check("边数", g.edgeCount(), 3);
        check("A->B 存在", g.edges[0][1], 1);
        check("B->A 不存在", g.edges[1][0], 0);
        System.out.println("初始邻接矩阵：");
        g.displayGraph();

        g.InsertArc("A", "C");
        check("插入 A->C 后边数", g.edgeCount(), 4);
        check("edges[A][C]", g.edges[0][2], 1);
        check("edges[C][A] 仍为 0", g.edges[2][0], 0);

        g.InsertArc("B", "A");
        check("插入 B->A 后边数", g.edgeCount(), 5);
        check("edges[B][A]", g.edges[1][0], 1);
        check("edges[A][B] 仍为 1", g.edges[0][1], 1);
        checkThrows("重复插入 B->A 应报错", () -> g.InsertArc("B", "A"), IllegalArgumentException.class);

        g.DeleteArc("A", "B");
        check("删除 A->B 后边数", g.edgeCount(), 4);
        check("edges[A][B]", g.edges[0][1], 0);
        check("edges[B][A] 保留", g.edges[1][0], 1);

        g.DeleteArc(0, 2);
        check("按下标删除 A->C 后边数", g.edgeCount(), 3);
        check("edges[A][C]", g.edges[0][2], 0);

        g.InsertArc("A", "C");
        check("删除后可重新插入 A->C", g.edgeCount(), 4);
        check("重新插入后 edges[A][C]", g.edges[0][2], 1);
        g.DeleteArc("A", "C");
        check("再次删除 A->C 后边数", g.edgeCount(), 3);

        checkThrows("删除已删边 A->B 应报错", () -> g.DeleteArc("A", "B"), IllegalArgumentException.class);
        g.DeleteArc("B", "A");
        check("清理 B->A 后边数", g.edgeCount(), 2);
        check("edges[B][A] 清零", g.edges[1][0], 0);
        checkThrows("重复删除 B->A 应报错", () -> g.DeleteArc("B", "A"), IllegalArgumentException.class);
        System.out.println("操作后的邻接矩阵：");
        g.displayGraph();
    }

    private static void testClear() {
        System.out.println("=== 清空与空图 ===");
        MatGraphClass g = new MatGraphClass();
        g.clear();
        check("清空后顶点数", g.vertexCount(), 0);
        check("清空后边数", g.edgeCount(), 0);
        check("清空后 locateVex(A)", g.locateVex("A"), -1);
        checkThrows("空图插入边应报错", () -> g.InsertArc("A", "B"), IllegalArgumentException.class);
        checkThrows("空图下标插入应报错", () -> g.InsertArc(0, 1), IndexOutOfBoundsException.class);
        checkThrows("空图删除边应报错", () -> g.DeleteArc("A", "B"), IllegalArgumentException.class);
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
