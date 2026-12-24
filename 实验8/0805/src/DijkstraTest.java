import java.util.LinkedList;

public class DijkstraTest {
    private static final int INF = 0x3f3f3f3f;
    private static int pass = 0;
    private static int fail = 0;

    public static void main(String[] args) {
        testUndirectedNetwork();
        testDirectedUnreachable();
        testUnweightedNetwork();
        testNegativeEdgeRejected();

        System.out.println();
        System.out.println("测试结束：通过 " + pass + " 项，失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    private static void testUndirectedNetwork() {
        System.out.println("=== 无向网：求源点 A 到其余各顶点的最短路径 ===");
        String[] vexs = {"A", "B", "C", "D", "E"};
        int[][] a = {
                {0,   10,  INF, 30,  100},
                {10,  0,   50,  INF, INF},
                {INF, 50,  0,   20,  10},
                {30,  INF, 20,  0,   60},
                {100, INF, 10,  60,  0}
        };
        AdjGraphClass g = new AdjGraphClass();
        g.createGraph(a, vexs, false, true);

        check("顶点数", g.n, 5);
        check("边数", g.e, 7);
        int[] prev = new int[g.n];
        int[] dist = g.dijkstra(0, prev);

        int[] expectedDist = {0, 10, 50, 30, 60};
        int[] expectedPrev = {-1, 0, 3, 0, 2};
        printResult(g, dist, prev);
        for (int i = 0; i < expectedDist.length; i++) {
            check("A 到 " + g.adjlist[i].data + " 的距离", dist[i], expectedDist[i]);
            check("A 到 " + g.adjlist[i].data + " 的前驱", prev[i], expectedPrev[i]);
        }
        check("路径 A->C", path(g, prev, 0, 2), "A->D->C");
        check("路径 A->E", path(g, prev, 0, 4), "A->D->C->E");
        check("Dijkstra(A,E)", g.Dijkstra(0, 4), 60);
        check("Dijkstra(A,A)", g.Dijkstra(0, 0), 0);
    }

    private static void testDirectedUnreachable() {
        System.out.println();
        System.out.println("=== 有向网：源点 A 与孤立顶点 F（不可达） ===");
        String[] vexs = {"A", "B", "C", "D", "E", "F"};
        int[][] a = {
                {0,   4,   1,   INF, INF, INF},
                {INF, 0,   INF, 1,   INF, INF},
                {INF, 2,   0,   5,   INF, INF},
                {INF, INF, INF, 0,   3,   INF},
                {INF, INF, INF, INF, 0,   INF},
                {INF, INF, INF, INF, INF, 0}
        };
        AdjGraphClass g = new AdjGraphClass();
        g.createGraph(a, vexs, true, true);

        check("顶点数", g.n, 6);
        check("边数", g.e, 6);
        int[] prev = new int[g.n];
        int[] dist = g.dijkstra(0, prev);

        int[] expectedDist = {0, 3, 1, 4, 7, INF};
        int[] expectedPrev = {-1, 2, 0, 1, 3, -1};
        printResult(g, dist, prev);
        for (int i = 0; i < expectedDist.length; i++) {
            check("A 到 " + g.adjlist[i].data + " 的距离", dist[i], expectedDist[i]);
            check("A 到 " + g.adjlist[i].data + " 的前驱", prev[i], expectedPrev[i]);
        }
        check("路径 A->B", path(g, prev, 0, 1), "A->C->B");
        check("路径 A->D", path(g, prev, 0, 3), "A->C->B->D");
        check("路径 A->E", path(g, prev, 0, 4), "A->C->B->D->E");
        check("F 不可达", dist[5] >= INF, true);
        check("Dijkstra(A,F)=INF", g.Dijkstra(0, 5), INF);
        check("Dijkstra(A,B)", g.Dijkstra(0, 1), 3);
        check("Dijkstra(F,A)=INF", g.Dijkstra(5, 0), INF);
        checkThrows("dijkstra(-1) 应报错", () -> g.dijkstra(-1), IndexOutOfBoundsException.class);
        checkThrows("Dijkstra(0,6) 应报错", () -> g.Dijkstra(0, 6), IndexOutOfBoundsException.class);
    }

    private static void testUnweightedNetwork() {
        System.out.println();
        System.out.println("=== 无权无向图：每条边按权值 1 计算 ===");
        String[] vexs = {"A", "B", "C", "D"};
        int[][] a = {
                {0, 1, 0, 1},
                {1, 0, 1, 0},
                {0, 1, 0, 0},
                {1, 0, 0, 0}
        };
        AdjGraphClass g = new AdjGraphClass();
        g.createGraph(a, vexs, false, false);

        check("顶点数", g.n, 4);
        check("边数", g.e, 3);
        int[] prev = new int[g.n];
        int[] dist = g.dijkstra(0, prev);
        check("A 到 A 的距离", dist[0], 0);
        check("A 到 B 的距离", dist[1], 1);
        check("A 到 C 的距离", dist[2], 2);
        check("A 到 D 的距离", dist[3], 1);
        check("路径 A->C", path(g, prev, 0, 2), "A->B->C");
    }

    private static void testNegativeEdgeRejected() {
        System.out.println();
        System.out.println("=== 含负权边的图 ===");
        int[][] a = {
                {0,  -1, 2},
                {INF, 0, INF},
                {INF, INF, 0}
        };
        checkThrows("含负权边建图应报错",
                () -> new AdjGraphClass().createGraph(a, new String[]{"A", "B", "C"}, true, true),
                IllegalArgumentException.class);
    }

    private static String path(AdjGraphClass g, int[] prev, int start, int end) {
        if (end < 0 || end >= g.n || prev[end] == -1 && start != end) return "不可达";
        LinkedList<String> stack = new LinkedList<>();
        int cur = end;
        while (cur != -1) {
            stack.addFirst(g.adjlist[cur].data);
            cur = prev[cur];
        }
        return String.join("->", stack);
    }

    private static void printResult(AdjGraphClass g, int[] dist, int[] prev) {
        System.out.println("源点到各顶点的最短路径：");
        for (int i = 0; i < g.n; i++) {
            String d = dist[i] >= INF ? "∞" : String.valueOf(dist[i]);
            String p = dist[i] >= INF ? "不可达" : path(g, prev, 0, i);
            System.out.println("  " + g.adjlist[0].data + " -> " + g.adjlist[i].data
                    + "：dist=" + d + "，路径=" + p);
        }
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
