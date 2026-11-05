public class TupTest {
    public static void main(String[] args) {
        int[][] A = new int[][]{
                {0, 2, 0},
                {4, 0, 6},
                {0, 8, 0}
        };
        int[][] B = new int[][]{
                {1, 0, 0},
                {0, 5, 0},
                {0, 0, 9}
        };
        TupClass tc1 = new TupClass();
        tc1.CreateTup(A,A.length,A[0].length);
        tc1.DispTup();
        TupClass tc2 = new TupClass();
        tc2.CreateTup(B,B.length,B[0].length);
        TupClass res = new TupClass();
        res.Add(tc1,tc2);
        res.DispTup();
        System.out.println(res.IsEqual(tc1,tc1));
        System.out.println(res.IsEqual(tc1,tc2));
        System.out.println(tc1.IsSymmetric());
        System.out.println(tc2.IsSymmetric());
        res.Multiply(tc1,tc2);
        res.DispTup();
    }
}
