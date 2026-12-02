public class BTTest {
    public static void main(String[] args) {
        String str1 = "A(B(C,D),E(,F(G,)))";
        String str2 = "A(B(C,D),E(,F(G,)))";
        String str3 = "A(B(),E(,F))";
        BTreeClass bt1 = new BTreeClass();
        BTreeClass bt2 = new BTreeClass();
        BTreeClass bt3 = new BTreeClass();
        bt1.CreateBtree(str1);
        bt2.CreateBtree(str2);
        bt3.CreateBtree(str3);
        bt1.PreOrder();
        bt1.InOrder();
        bt1.PostOrder();
        bt1.LevelOrder();
        System.out.println(bt1.NodeCount());
        System.out.println(bt1.LeafCount());
        System.out.println(bt1.DepthCount());
        System.out.println(bt1.FindNode('A'));
        System.out.println(bt1.FindNode('x'));
        System.out.println(bt1.Equal(bt2));
        System.out.println(bt1.Equal(bt3));
    }
}
