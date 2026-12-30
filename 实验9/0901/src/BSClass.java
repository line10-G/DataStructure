import java.util.Arrays;

public class BSClass {
    private final int MAX = 100;
    int[] arr = new int[MAX];
    int length = 0;

    public void createArray(int[] list) {
        if (list == null)
            throw new IllegalArgumentException("输入数组不能为空");
        if (list.length > MAX)
            throw new IllegalArgumentException("元素个数超过容量 " + MAX);
        System.arraycopy(list, 0, arr, 0, list.length);
        length = list.length;
        Arrays.sort(arr, 0, length);
    }

    public int binarySearch(int key) {
        int low = 0, high = length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == key)
                return mid;
            else if (arr[mid] > key)
                high = mid - 1;
            else
                low = mid + 1;
        }
        return -1;
    }

    public int binarySearchRec(int key) {
        return binarySearchRec(key, 0, length - 1);
    }

    private int binarySearchRec(int key, int low, int high) {
        if (low > high)
            return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == key)
            return mid;
        else if (arr[mid] > key)
            return binarySearchRec(key, low, mid - 1);
        else
            return binarySearchRec(key, mid + 1, high);
    }

    public void display() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < length; i++) {
            sb.append(arr[i]);
            if (i < length - 1) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb);
    }
}
