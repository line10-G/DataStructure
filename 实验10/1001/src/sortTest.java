import java.util.Arrays;
import java.util.Scanner;

public class sortTest {
    private static final int[] DEFAULT_DATA = {45, 12, 78, 3, 56, 90, 23, 67, 34, 89};

    private static final String[] NAMES = {
            "", "直接插入排序", "希尔排序", "冒泡排序", "快速排序", "简单选择排序", "堆排序"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sort sorter = new sort();
        int[] data = DEFAULT_DATA.clone();
        while (true) {
            System.out.println();
            System.out.println("当前待排序数据（" + data.length + " 个）：" + Arrays.toString(data));
            System.out.println("  1. 直接插入排序");
            System.out.println("  2. 希尔排序");
            System.out.println("  3. 冒泡排序");
            System.out.println("  4. 快速排序");
            System.out.println("  5. 简单选择排序");
            System.out.println("  6. 堆排序");
            System.out.println("  7. 重新输入数据");
            System.out.println("  8. 依次运行全部算法");
            System.out.println("  0. 退出");
            System.out.print("请输入编号：");

            if (!sc.hasNextLine()) break;          // 输入结束
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("程序结束。");
                break;
            }
            if (choice.equals("7")) {
                int[] input = inputData(sc);
                if (input != null) {
                    data = input;
                    System.out.println("数据已更新为：" + Arrays.toString(data));
                }
                continue;
            }
            if (choice.equals("8")) {
                for (int k = 1; k <= 6; k++) run(sorter, k, data);
                continue;
            }
            if (choice.equals("1") || choice.equals("2") || choice.equals("3")
                    || choice.equals("4") || choice.equals("5") || choice.equals("6")) {
                run(sorter, Integer.parseInt(choice), data);
                continue;
            }
            System.out.println("输入无效，请输入 0~8 之间的编号。");
        }
        sc.close();
    }

    private static void run(sort sorter, int k, int[] data) {
        int[] result;
        switch (k) {
            case 1: result = sorter.insertSort(data); break;
            case 2: result = sorter.shellSort(data);  break;
            case 3: result = sorter.bubbleSort(data); break;
            case 4: result = sorter.quickSort(data);  break;
            case 5: result = sorter.selectSort(data); break;
            default: result = sorter.heapSort(data);  break;
        }
        System.out.println();
        System.out.println("---- " + NAMES[k] + " ----");
        System.out.println("排序前：" + Arrays.toString(data));
        System.out.println("排序后：" + Arrays.toString(result));
        System.out.println("关键字比较次数：" + sorter.compareCount
                + "，记录移动次数：" + sorter.moveCount);
    }

    private static int[] inputData(Scanner sc) {
        System.out.println("请输入一组整数（用空格分隔，也可用逗号），回车结束：");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("未输入任何数据，保持原数据。");
            return null;
        }
        String[] parts = line.split("[\\s,，]+");
        int[] arr = new int[parts.length];
        try {
            for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i]);
        } catch (NumberFormatException e) {
            System.out.println("输入中包含非整数内容，保持原数据。");
            return null;
        }
        return arr;
    }
}
