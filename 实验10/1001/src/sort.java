import java.util.Arrays;

public class sort {
    public int compareCount;
    public int moveCount;

    private void resetCount() {
        compareCount = 0;
        moveCount = 0;
    }

    private void swap(int[] R, int i, int j) {
        int tmp = R[i];
        R[i] = R[j];
        R[j] = tmp;
        moveCount += 3;
    }

    public int[] insertSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        for (int i = 1; i < R.length; i++) {
            int tmp = R[i];
            moveCount++;
            int j = i - 1;
            while (j >= 0) {
                compareCount++;
                if (R[j] <= tmp) break;
                R[j + 1] = R[j];
                moveCount++;
                j--;
            }
            R[j + 1] = tmp;
            moveCount++;
        }
        return R;
    }

    public int[] shellSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        int n = R.length;
        for (int d = n / 2; d >= 1; d = d / 2) {
            for (int i = d; i < n; i++) {
                int tmp = R[i];
                moveCount++;
                int j = i - d;
                while (j >= 0) {
                    compareCount++;
                    if (R[j] <= tmp) break;
                    R[j + d] = R[j];
                    moveCount++;
                    j = j - d;
                }
                R[j + d] = tmp;
                moveCount++;
            }
        }
        return R;
    }

    public int[] bubbleSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        int n = R.length;
        boolean exchange;
        for (int i = 0; i < n - 1; i++) {
            exchange = false;
            for (int j = n - 1; j > i; j--) {
                compareCount++;
                if (R[j] < R[j - 1]) {
                    swap(R, j, j - 1);
                    exchange = true;
                }
            }
            if (!exchange) break;
        }
        return R;
    }

    public int[] quickSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        quickSort(R, 0, R.length - 1);
        return R;
    }

    private void quickSort(int[] R, int s, int t) {
        if (s >= t) return;
        int i = s, j = t;
        int tmp = R[i];
        moveCount++;
        while (i < j) {
            while (i < j) {
                compareCount++;
                if (R[j] < tmp) break;
                j--;
            }
            R[i] = R[j];
            moveCount++;
            while (i < j) {
                compareCount++;
                if (R[i] > tmp) break;
                i++;
            }
            R[j] = R[i];
            moveCount++;
        }
        R[i] = tmp;
        moveCount++;
        quickSort(R, s, i - 1);
        quickSort(R, i + 1, t);
    }

    public int[] selectSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        for (int i = 0; i < R.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < R.length; j++) {
                compareCount++;
                if (R[j] < R[min]) min = j;
            }
            if (min != i) swap(R, i, min);
        }
        return R;
    }

    public int[] heapSort(int[] src) {
        int[] R = src.clone();
        resetCount();
        int n = R.length;
        for (int i = n / 2 - 1; i >= 0; i--) sift(R, i, n - 1);
        for (int i = n - 1; i >= 1; i--) {
            swap(R, 0, i);
            sift(R, 0, i - 1);
        }
        return R;
    }

    private void sift(int[] R, int low, int high) {
        int i = low;
        int j = 2 * i + 1;
        int tmp = R[i];
        moveCount++;
        while (j <= high) {
            if (j < high) {
                compareCount++;
                if (R[j + 1] > R[j]) j++;
            }
            compareCount++;
            if (tmp >= R[j]) break;
            R[i] = R[j];
            moveCount++;
            i = j;
            j = 2 * i + 1;
        }
        R[i] = tmp;
        moveCount++;
    }

    public static String show(int[] R) {
        return Arrays.toString(R);
    }
}
