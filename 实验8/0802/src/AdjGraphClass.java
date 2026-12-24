import java.util.*;

public class AdjGraphClass implements GraphADT {
    final int MAXV = 100;
    final int INF = 0x3f3f3f3f;
    VNode[] adjlist = new VNode[MAXV];
    int n,e;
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
        clear();
        this.directed = directed;
        this.weighted = weighted;
        this.n = len;

        int count = 0;
        int none = noEdge();
        for(int i = 0; i < n; i++){
            VNode node = new VNode(vexs[i]);
            node.firstarc = null;
            adjlist[i] = node;
            for(int j = 0; j < n; j++){
                if(i!=j && a[i][j]!=none){
                    count++;
                    ArcNode arc = new ArcNode(j,a[i][j]);
                    arc.nextarc = node.firstarc;
                    node.firstarc = arc;
                }
            }
        }
        e = directed ? count : count / 2;
    }

    private int noEdge(){return weighted?INF:0;}

    @Override
    public void displayGraph() {
        for(int i = 0; i < n; i++){
            VNode node = adjlist[i];
            System.out.print(node.data+"->");
            ArcNode arc = node.firstarc;
            while(arc!=null){
                System.out.print(arc.adjvex);
                if(weighted) System.out.print("|" + arc.weight);
                System.out.print("->");
                arc = arc.nextarc;
            }
            System.out.println("null");
        }
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= n) throw new IndexOutOfBoundsException("顶点下标越界: " + i);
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
        for(int i = 0; i < n; i++){
            if(adjlist[i].data.equals(v)){
                loc = i;
                break;
            }
        }
        return loc;
    }

    @Override
    public String getVex(int i) {
        checkIndex(i);
        return adjlist[i].data;
    }

    @Override
    public void setVex(int i, String v) {
        checkIndex(i);
        adjlist[i].data = v;
    }

    @Override
    public boolean existEdge(int i, int j) {
        checkIndex(i);
        checkIndex(j);
        ArcNode temp = adjlist[i].firstarc;
        while (temp!= null) {
            if(temp.adjvex == j)return true;
            temp = temp.nextarc;
        }
        return false;
    }

    @Override
    public int weight(int i, int j) {
        if(!weighted) throw new IllegalArgumentException("无权图没有权值");
        checkIndex(i);
        checkIndex(j);
        ArcNode temp = adjlist[i].firstarc;
        while (temp!= null) {
            if(temp.adjvex == j)return temp.weight;
            temp = temp.nextarc;
        }
        return INF;
    }

    @Override
    public int degree(int i) {
        checkIndex(i);
        if(directed) return inDegree(i) + outDegree(i);
        int count = 0;
        ArcNode temp = adjlist[i].firstarc;
        while (temp!= null) {
            count++;
            temp = temp.nextarc;
        }
        return count;
    }

    @Override
    public int inDegree(int j) {
        checkIndex(j);
        if(!directed) throw new IllegalArgumentException("无向图没有入度");
        int count = 0;
        for(int i=0;i<n;i++){
            ArcNode temp = adjlist[i].firstarc;
            while (temp!= null) {
                if(temp.adjvex == j){
                    count++;
                    break;
                }
                temp = temp.nextarc;
            }
        }
        return count;
    }

    @Override
    public int outDegree(int i) {
        checkIndex(i);
        if(!directed) throw new IllegalArgumentException("无向图没有出度");
        int count = 0;
        ArcNode temp = adjlist[i].firstarc;
        while (temp!= null) {
            count++;
            temp = temp.nextarc;
        }
        return count;
    }

    @Override
    public int firstAdjVex(int i) {
        checkIndex(i);
        if(adjlist[i].firstarc != null) return adjlist[i].firstarc.adjvex;
        return -1;
    }

    @Override
    public int nextAdjVex(int i, int w) {
        checkIndex(i);
        if(w<-1 || w>=n) throw new IndexOutOfBoundsException("邻接点下标越界：" + w);
        if(w == -1) return firstAdjVex(i);
        ArcNode temp = adjlist[i].firstarc;
        while(temp!=null){
            if(temp.adjvex == w)break;
            temp = temp.nextarc;
        }
        if(temp!=null && temp.nextarc!=null)return temp.nextarc.adjvex;
        return -1;
    }

    @Override
    public void insertEdge(int i, int j, int w) {
        checkIndex(i);
        checkIndex(j);
        if(i == j) throw new IllegalArgumentException("不支持自环");
        if(existEdge(i, j)) throw new IllegalArgumentException("边已存在：" + i + "->" + j);
        if(!weighted) w = 1;
        else if(w == INF) throw new IllegalArgumentException("权值不能为INF");
        addArc(i, j, w);
        if(!directed) addArc(j, i, w);
        e++;
    }

    private void addArc(int i, int j, int w) {
        ArcNode arc = new ArcNode(j, w);
        arc.nextarc = adjlist[i].firstarc;
        adjlist[i].firstarc = arc;
    }

    private void removeArc(int i, int j) {
        ArcNode pre = null;
        ArcNode temp = adjlist[i].firstarc;
        while(temp != null && temp.adjvex != j){
            pre = temp;
            temp = temp.nextarc;
        }
        if(temp == null) return;
        if(pre == null) adjlist[i].firstarc = temp.nextarc;
        else pre.nextarc = temp.nextarc;
    }

    @Override
    public void deleteEdge(int i, int j) {
        checkIndex(i);
        checkIndex(j);
        if(!existEdge(i, j)) throw new IllegalArgumentException("该边不存在");
        removeArc(i, j);
        if(!directed) removeArc(j, i);
        e--;
    }

    @Override
    public int insertVex(String v) {
        if(n>=MAXV) throw new IllegalArgumentException("图已满，MAXV="+MAXV);
        VNode node = new VNode(v);
        adjlist[n++] = node;
        return n-1;
    }

    @Override
    public void deleteVex(int loc) {
        checkIndex(loc);
        int out = 0, in = 0;
        for(int i = 0; i < n; i++){
            ArcNode t = adjlist[i].firstarc;
            while(t != null){
                if(i == loc) out++;
                else if(t.adjvex == loc) in++;
                t = t.nextarc;
            }
        }
        e -= directed ? out + in : out;
        for(int i=loc;i<n-1;i++){
            adjlist[i] = adjlist[i+1];
        }
        n--;
        for(int i=0;i<n;i++){
            ArcNode pre = null;
            ArcNode temp = adjlist[i].firstarc;
            while(temp!=null){
                if(temp.adjvex == loc){
                    if(pre==null) adjlist[i].firstarc = temp.nextarc;
                    else pre.nextarc = temp.nextarc;
                    temp = temp.nextarc;
                    continue;
                }
                if(temp.adjvex > loc) temp.adjvex--;
                pre = temp;
                temp = temp.nextarc;
            }
        }
    }

    @Override
    public void clear() {
        n = e = 0;
        directed = false;
        weighted = false;
        adjlist = new VNode[MAXV];
    }

    @Override
    public List<String> dfs(int start) {
        checkIndex(start);
        List<String> list = new ArrayList<>();
        boolean[] visited = new boolean[n];
        dfsCore(start,visited,list);
        return list;
    }

    @Override
    public List<String> dfsAll() {
        List<String> list = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i])dfsCore(i,visited,list);
        }
        return list;
    }

    private void dfsCore(int start, boolean[] visited, List<String> list){
        visited[start] = true;
        list.add(adjlist[start].data);
        ArcNode temp = adjlist[start].firstarc;
        while(temp!=null){ //visited判断如果在循环条件上，遇到第一个不满足的就会跳出循环
            if(!visited[temp.adjvex]) dfsCore(temp.adjvex,visited,list);
            temp = temp.nextarc;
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
        for(int i=0;i<n;i++){
            if(!visited[i]) bfsCore(i, visited, list);
        }
        return list;
    }

    private void bfsCore(int start, boolean[] visited, List<String> list) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;
        list.add(adjlist[start].data);
        while(!queue.isEmpty()){
            int index = queue.poll();
            ArcNode temp = adjlist[index].firstarc;
            while(temp!=null){
                if(!visited[temp.adjvex]){
                    visited[temp.adjvex] = true;
                    queue.add(temp.adjvex);
                    list.add(adjlist[temp.adjvex].data);
                }
                temp = temp.nextarc;
            }
        }
    }
}
