public class BTTest {
    public static void main(String[] args) {
        String strPre = "ABDGEHCFIJK";
        String strIn = "DGBHEAFJIKC";
        String strPrecpltbt="ABC";
        String strIncpltbt="BAC";
        BTreeClass bt1 = new BTreeClass();
        bt1.CreateTree(strPre,strIn);
        System.out.println(bt1.WidthCount());
        System.out.println(bt1.isCompleteBTree());
        BTreeClass bt2 = new BTreeClass();
        bt2.CreateTree(strPrecpltbt,strIncpltbt);
        System.out.println(bt2.isCompleteBTree());
    }
}
