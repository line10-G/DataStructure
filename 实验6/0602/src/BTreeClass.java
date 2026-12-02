import java.util.LinkedList;
import java.util.Queue;

public class BTreeClass {
    BTNode<Character> root;

    //由先根遍历和中根遍历建立二叉树
    public BTNode<Character> CreateTree(String strPre,String strIn){
        if (strPre == null || strIn == null || strPre.length() != strIn.length() || strPre.isEmpty()) return null;
        char c = strPre.charAt(0);
        BTNode<Character> t = new BTNode<>(c);
        if(root==null) root=t;
        int i = strIn.indexOf(c);
        if (i < 0) return null;
        t.lchild = CreateTree(strPre.substring(1, 1 + i), strIn.substring(0, i));
        t.rchild = CreateTree(strPre.substring(1 + i), strIn.substring(i + 1));
        return t;
    }

    //求二叉树宽度
    public int WidthCount(){
        return WidthCount(root);
    }

    private int WidthCount(BTNode<Character> root){
        if(root==null) return 0;
        int width = 1;
        BTNode<Character> last = root;
        LinkedList<BTNode<Character>> linkedList = new LinkedList<>();
        linkedList.add(root);
        while(!linkedList.isEmpty()){
            BTNode<Character> node = linkedList.poll();
            if(node.lchild!=null) linkedList.add(node.lchild);
            if(node.rchild!=null) linkedList.add(node.rchild);
            if(node==last){
                width = Math.max(width, linkedList.size());
                last = linkedList.peekLast();//queue标准库里面没有查看最后一个元素的函数
            }
        }
        return width;
    }

    //判断一颗二叉树是否为完全二叉树
    public boolean isCompleteBTree(){
        return isCompleteBTree(root);
    }

    private boolean isCompleteBTree(BTNode<Character> t){
        if(t==null) return true;
        boolean flag = false;
        Queue<BTNode<Character>> queue = new LinkedList<>();
        queue.add(t);
        while(!queue.isEmpty()){
            BTNode<Character> tmp = queue.poll();
            if(flag && (tmp.lchild!=null || tmp.rchild!=null))return false;
            if(tmp.lchild!=null) queue.add(tmp.lchild);
            else flag = true;
            if(tmp.rchild!=null){
                if(flag)return false;
                queue.add(tmp.rchild);
            }else flag = true;
        }
        return true;
    }
}
