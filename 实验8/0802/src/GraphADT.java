import java.util.List;

public interface GraphADT {
    void createGraph(int[][] a, String[] vexs, boolean directed, boolean weighted);
    void displayGraph();
    int vertexCount();
    int edgeCount();
    int locateVex(String v);
    String getVex(int i);
    void setVex(int i, String v);
    boolean existEdge(int i, int j);
    int weight(int i, int j);
    int degree(int i);
    int inDegree(int i);
    int outDegree(int i);
    int firstAdjVex(int i);
    int nextAdjVex(int i, int w);
    void insertEdge(int i, int j, int w);
    void deleteEdge(int i, int j);
    int insertVex(String v);
    void deleteVex(int i);
    void clear();
    List<String> dfs(int start);
    List<String> dfsAll();
    List<String> bfs(int start);
    List<String> bfsAll();
}
