public class HuffmanClass {
    private final HuffmanNode[] ht;
    private final int n;

    public HuffmanClass(char[] chars, double[] weights){
        this.n = chars.length;
        int size = 2 * n - 1;
        ht = new HuffmanNode[size];

        for(int i=0;i<n;i++){
            ht[i] = new HuffmanNode(chars[i], weights[i]);
        }

        for(int i=n;i<size;i++){
            ht[i] = new HuffmanNode(0);
        }
        build();
    }

    private int[] select(int limit){
        int m1 = -1, m2 = -1;
        for(int i=0;i<limit;i++){
            if(ht[i].parent != -1){
                continue;
            }
            if(m1 == -1 || ht[i].weight < ht[m1].weight){
                m2 = m1;
                m1 = i;
            }else if(m2 == -1 || ht[i].weight < ht[m2].weight){
                m2 = i;
            }
        }
        return new int[]{m1,m2};
    }

    private void build(){
        int size = 2 * n - 1;
        for(int p=n;p<size;p++){
            int[] s = select(p);
            int a = s[0], b = s[1];

            ht[p].weight = ht[a].weight + ht[b].weight;
            ht[p].lChild = a;
            ht[p].rChild = b;
            ht[a].parent = p;
            ht[b].parent = p;
        }
    }

    public String getCode(char c){
        int idx = -1;
        for(int i=0;i<n;i++){
            if(ht[i].data == c){
                idx = i;
                break;
            }
        }
        if(idx == -1){
            return null;
        }

        StringBuilder sb = new StringBuilder();
        int cur = idx;
        while(ht[cur].parent != -1){
            int p = ht[cur].parent;
            sb.append(ht[p].lChild == cur?'0':'1');
            cur = p;
        }
        return sb.reverse().toString();
    }

    public String encode(String strOriginal){
        StringBuilder strEncode = new StringBuilder();
        for(int i=0;i<strOriginal.length();i++){
            String code = getCode(strOriginal.charAt(i));
            if(code == null) throw new IllegalArgumentException("字符不在编码表内");
            strEncode.append(code);//否则在传入不在编码表的字符时候，会返回null导致乱码
        }
        return strEncode.toString();
    }

    public String decode(String strEncode) {
        int root = 2 * n - 2;// 根就是最后一格
        int cur  = root;
        StringBuilder strDecode = new StringBuilder();

        for (int i=0;i<strEncode.length();i++) {
            cur = strEncode.charAt(i) == '0' ? ht[cur].lChild : ht[cur].rChild;
            if (ht[cur].lChild == -1) {
                strDecode.append(ht[cur].data);
                cur = root;
            }
        }
        return strDecode.toString();
    }

}
