
import java.util.List;

public class CountingSort implements Sorting<Integer> {

    @Override
    public void sort(List<Integer> nums) {

        int[] count = new int[128];

        for (int num : nums) {
            count[num]++;
        }

        int index = 0;

        for (int value = 0; value < 128; value++) {

            while (count[value] > 0) {

                nums.set(index, value);

                index++;
                count[value]--;
            }
        }
        for (int num : nums) {
                    System.out.print(num + " ");
                }
    }
}
