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

    public void createTup(int[][] A, int m, int n) {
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

    public TupClass transform(TupClass a) {
        TupClass b = new TupClass();
        b.rows = a.rows;
        b.cols = a.cols;
        b.nums = a.nums;
        for (int v = 0; v < a.cols; v++) {
            for (int k = 0; k < a.nums; k++) {
                if (a.data.get(k).c == v) {
                    TupElem p = new TupElem(a.data.get(k).c, a.data.get(k).r, a.data.get(k).d);
                    b.data.add(p);
                }
            }
        }
        return b;
    }

    public void dispTup() {
        if (nums <= 0) return;
        System.out.printf("行数=%d,列数=%d,非零元素个数=%d\n", rows, cols, nums);
        for (int i = 0; i < nums; i++) {
            System.out.printf("%5d%5d%5d\n", data.get(i).r, data.get(i).c, data.get(i).d);
        }
    }
}