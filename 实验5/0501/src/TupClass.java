import java.util.ArrayList;

public class TupClass {
    int rows;
    int cols;
    int nums;
    ArrayList<TupElem> data;

    public TupClass() {
        data = new ArrayList<>();
        nums = 0;
    }

    public void CreateTup(int[][] A, int m, int n) {
        data.clear();
        rows = m;
        cols = n;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i][j] != 0) {
                    data.add(new TupElem(i, j, A[i][j]));
                    nums++;
                }
            }
        }
    }

    public boolean SetValue(int i,int j,int x){
        int k=0;
        if(i<0 || i>=rows || j<0 || j>=cols)return false;
        while(k<nums && data.get(k).r < i) k++;
        while(k<nums && data.get(k).r==i && data.get(k).c < j) k++;
        if(k<nums && data.get(k).r==i && data.get(k).c==j){
            if(x==0){
                data.remove(k);
                nums--;
            }else{
                data.set(k,new TupElem(i, j, x));
            }
        }else if(x!=0){
            data.add(k, new TupElem(i, j, x));
            nums++;
        }
        return true;
    }

    public int GetValue(int i,int j){
        int k=0;
        if(i<0 || i>=rows || j<0 || j>=cols)return 0;
        while(k<nums && data.get(k).r<i)
            k++;
        while(k<nums && data.get(k).r==i && data.get(k).c<j)
            k++;
        if(k<nums && data.get(k).r==i && data.get(k).c==j)
            return data.get(k).d;
        return 0;
    }

    public void Add(TupClass a, TupClass b){
        rows = a.rows;
        cols = a.cols;
        ArrayList<TupElem> temp = new ArrayList<>();
        int i = 0, j = 0;
        while(i < a.nums && j < b.nums){
            TupElem p = a.data.get(i), q = b.data.get(j);
            if(p.r < q.r)                        { temp.add(p); i++; }
            else if(p.r > q.r)                   { temp.add(q); j++; }
            else if(p.c < q.c)                   { temp.add(p); i++; }
            else if(p.c > q.c)                   { temp.add(q); j++; }
            else {
                int s = p.d + q.d;
                if(s != 0) temp.add(new TupElem(p.r, p.c, s));
                i++; j++;
            }
        }
        while(i < a.nums) temp.add(a.data.get(i++));
        while(j < b.nums) temp.add(b.data.get(j++));
        data = temp;
        nums = temp.size();
    }


    public boolean IsEqual(TupClass a,TupClass b){
        if(a.nums != b.nums || a.cols != b.cols || a.rows != b.rows) return false;
        int i=0;
        while(i<a.nums){
            if(a.data.get(i).r!=b.data.get(i).r ||
                a.data.get(i).c!=b.data.get(i).c ||
                    a.data.get(i).d!=b.data.get(i).d)
                return false;
            i++;
        }
        return true;
    }

    public boolean IsSymmetric(){
        if(cols!=rows) return false;
        TupClass t =  new TupClass();
        t.Transform(this);
        return IsEqual(t,this);
    }

    public void Multiply(TupClass a,TupClass b){
        if(a.cols!=b.rows)throw new IllegalArgumentException("不符合矩阵乘法规则");
        data.clear();
        rows = a.rows;
        cols = b.cols;
        nums = 0;
        for(int i=0;i<a.nums;i++){
            TupElem p = a.data.get(i);
            for(int j=0;j<b.nums;j++){
                TupElem q = b.data.get(j);
                if(q.r==p.c){
                    SetValue(p.r,q.c,GetValue(p.r,q.c)+p.d*q.d);
                }
            }
        }
    }

    public void Transform(TupClass a) {
        rows = a.cols;
        cols = a.rows;
        data.clear();
        nums = a.nums;
        for (int v = 0; v < a.cols; v++) {
            for (int k = 0; k < a.nums; k++) {
                if (a.data.get(k).c == v) {
                    TupElem p = new TupElem(a.data.get(k).c, a.data.get(k).r, a.data.get(k).d);
                    data.add(p);
                }
            }
        }
    }

    public void DispTup() {
        if (nums <= 0) return;
        System.out.printf("行数=%d,列数=%d,非零元素个数=%d\n", rows, cols, nums);
        for (int i = 0; i < nums; i++) {
            System.out.printf("%5d%5d%5d\n", data.get(i).r, data.get(i).c, data.get(i).d);
        }
    }
}