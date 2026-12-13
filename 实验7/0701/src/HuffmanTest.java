public class HuffmanTest {
    public static void main(String[] args) {
        char[] chars = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
        double[] weights = {5, 29, 7, 8, 14, 23, 3, 11};

        HuffmanClass hc = new HuffmanClass(chars, weights);

        System.out.println("哈夫曼树中所有结点数据值：");
        hc.printNodes();

        System.out.println();
        System.out.println("各字符的哈夫曼编码：");
        hc.printCodes();
    }
}
