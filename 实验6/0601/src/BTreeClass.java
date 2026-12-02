import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BTreeClass {
    BTNode <Character> root = null;
    private char[] lst;
    private int index = 0;

    //先根遍历序列建立二叉树
    public void CreateBtree(String str){
        lst = new char[str.length()];
        Stack<BTNode> st = new Stack<>();
        BTNode <Character> p = new BTNode();
        boolean flag = true;
        char ch;
        int i=0;
        while(i<str.length()){
            ch = str.charAt(i);
            switch(ch){
                case '(':
                    st.push(p);
                    flag = true;
                    break;
                case ')':
                    st.pop();
                    break;
                case ',':
                    flag = false;
                    break;
                default:
                    p = new BTNode<>(ch);
                    if(root ==null) root =p;
                    else{
                        if(flag){
                            if(!st.empty())st.peek().lchild = p;
                        } else{
                            if(!st.empty())st.peek().rchild = p;
                        }
                    }
                    break;
            }
            i++;
        }
    }

    //先根遍历二叉树（递归算法）
    public void PreOrder(){
        index = 0;
        PreOrder(root);
        display();
    }

    private void PreOrder(BTNode<Character> t){
        if(t!=null){
            lst[index++] = t.data;
            PreOrder(t.lchild);
            PreOrder(t.rchild);
        }
    }

    //中根遍历二叉树（递归算法）
    public void InOrder(){
        index = 0;
        InOrder(root);
        display();
    }

    private void InOrder(BTNode<Character> t){
        if(t!=null){
            InOrder(t.lchild);
            lst[index++] = t.data;
            InOrder(t.rchild);
        }
    }

    //后根遍历二叉树（递归算法）
    public void PostOrder(){
        index = 0;
        PostOrder(root);
        display();
    }

    private void PostOrder(BTNode<Character> t){
        if(t!=null){
            PostOrder(t.lchild);
            PostOrder(t.rchild);
            lst[index++] = t.data;
        }
    }

    private void display(){
        for(int i=0;i<index;i++){
            System.out.print(lst[i]+" ");
        }
        System.out.println();
    }

    //层序遍历二叉树算法（自左向右）
    public void LevelOrder(){
        if(root==null) return;
        BTNode<Character> tmp;
        Queue<BTNode<Character>> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            tmp = q.poll();
            System.out.print(tmp.data+" ");
            if(tmp.lchild!=null){
                q.offer(tmp.lchild);
            }
            if(tmp.rchild!=null){
                q.offer(tmp.rchild);
            }
        }
        System.out.println();
    }

    //统计节点数目
    public int NodeCount(){
        return NodeCount(root);
    }

    private int NodeCount(BTNode<Character> t){
        if(t==null)return 0;
        return 1+NodeCount(t.lchild)+NodeCount(t.rchild);
    }

    //统计叶节点数目
    public int LeafCount(){
        return LeafCount(root);
    }

    private int LeafCount(BTNode<Character> t){
        if(t==null)return 0;
        return (t.lchild==null && t.rchild==null?1:0)+
                LeafCount(t.lchild)+LeafCount(t.rchild);
    }

    //计算二叉树的深度
    public int DepthCount(){
        return DepthCount(root);
    }

    private int DepthCount(BTNode<Character> t){
        if(t==null)return 0;
        return 1 + Math.max(DepthCount(t.lchild),DepthCount(t.rchild));
    }

    //结点数据查找
    public BTNode<Character> FindNode(char target){
        return FindNode(root,target);
    }

    private BTNode<Character> FindNode(BTNode<Character> t,char target){
        if(t==null)return null;
        else if(t.data==target)return t;
        else{
            BTNode<Character> p = FindNode(t.lchild,target);
            if(p!=null) return p;
            else return FindNode(t.rchild,target);
        }
    }

    //判断两棵树相等
    public boolean Equal(BTreeClass bt2){
        if(this==bt2) return true;//传自己比自己时候不加会报异常
        index = bt2.index = 0;
        PreOrder(root);
        bt2.PreOrder(bt2.root);
        if(!compare(bt2.lst,bt2.index)) return false;
        index = bt2.index = 0;
        InOrder(root);
        bt2.InOrder(bt2.root);
        return compare(bt2.lst,bt2.index);
    }

    private boolean compare(char[] lst,int k){
        if(index!=k) return false;
        for(int i=0;i<index;i++){
            if(lst[i]!=this.lst[i]) return false;
        }
        return true;
    }
}
