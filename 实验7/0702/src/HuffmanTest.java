public class HuffmanTest {
    public static void main(String[] args) {
        char[] chars = {' ','a','b','c','d','e','f','g','h','i',
                'j','k','l','m','n','o','p','q','r','s','t','u',
                'v','w','x','y','z'};
        double[] weights = {186,64,13,22,32,103,21,15,47,57,
                1,5,32,20,57,63,15,1,48,51,80,23,8,18,1,16,1};

        HuffmanClass hc =  new HuffmanClass(chars,weights);

        String strOriginal = "this program is my favourite";
        System.out.println("Original String: " + strOriginal);
        String strEncode = hc.encode(strOriginal);
        System.out.println("Encode String: "+strEncode);
        String strDecode = hc.decode(strEncode);
        System.out.println("Decode String: "+strDecode);

    }
}
