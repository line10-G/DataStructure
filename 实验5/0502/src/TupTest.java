public class TupTest {
    public static void main(String[] args) {
        int[][] A = new int[][]{
                {0, 2, 0},
                {4, 0, 6},
                {0, 8, 0}
        };
        TupClass tc1 = new TupClass();
        TupClass tc2;
        tc1.createTup(A,A.length,A[0].length);
        tc1.dispTup();
        System.out.println();
        tc2 = tc1.transform(tc1);
        tc2.dispTup();
    }
}
