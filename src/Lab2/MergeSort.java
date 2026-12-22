import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MergeSort implements Sorting<Integer> {
    private void slice(List<Integer> nums, int start, int end) {
        if (start >= end) {
            return;
        }
        // int middle = start + (end - start) / 2; ЕСЛи надо защиту от переполнения бахнуть
        int middle = (start + end) / 2;
        slice(nums, start, middle);
        slice(nums, middle + 1, end);
        merge(nums, start, middle, end);
    }

    private void merge(List<Integer> nums, int start, int middle, int end) {
        List<Integer> left = new ArrayList<>(nums.subList(start, middle + 1));
        int i = 0;
        int j = middle + 1;

        for (int k = start; i < left.size(); k++) {
            if (j > end || left.get(i) <= nums.get(j)) {
                nums.set(k, left.get(i++));
            } else {
                nums.set(k, nums.get(j++));
            }
        }
    }

    @Override
    public void sort(List<Integer> nums) {
        slice(nums, 0, nums.size() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<Integer> nums = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            nums.add(scanner.nextInt());
        }

        new MergeSort().sort(nums);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(nums.get(i));
        }
        System.out.println(result);
    }
}
