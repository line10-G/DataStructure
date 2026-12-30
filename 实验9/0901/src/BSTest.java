public class BSTest {
    private static int fail = 0;

    public static void main(String[] args) {
        BSClass bs = new BSClass();
        bs.createArray(new int[]{45, 12, 78, 3, 56, 90, 23, 67, 34, 89});
        bs.display();

        for (int key : new int[]{3, 45, 90})
            check(bs, key, true);
        for (int key : new int[]{2, 50, 100})
            check(bs, key, false);

        System.out.println();
        System.out.println(fail == 0 ? "全部通过" : "失败 " + fail + " 项");
        if (fail > 0) System.exit(1);
    }

    private static void check(BSClass bs, int key, boolean expectFound) {
        int iter = bs.binarySearch(key);
        int rec = bs.binarySearchRec(key);
        boolean ok = expectFound
                ? iter >= 0 && bs.arr[iter] == key && rec >= 0 && bs.arr[rec] == key
                : iter == -1 && rec == -1;
        if (ok) {
            System.out.println("[OK]   查找 " + key + "：非递归=" + iter + "，递归=" + rec);
        } else {
            fail++;
            System.out.println("[FAIL] 查找 " + key + "：非递归=" + iter + "，递归=" + rec);
        }
    }
}
