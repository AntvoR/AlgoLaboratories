
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentSort implements Sorting<Student> {

    private void quickSortByAge(List<Student> students, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivot = students.get((left + right) / 2).getAge();
        int i = left;
        int j = right;

        while (i <= j) {
            while (students.get(i).getAge() < pivot) {
                i++;
            }

            while (students.get(j).getAge() > pivot) {
                j--;
            }

            if (i <= j) {
                Student temp = students.get(i);
                students.set(i, students.get(j));
                students.set(j, temp);

                i++;
                j--;
            }
        }

        quickSortByAge(students, left, j);
        quickSortByAge(students, i, right);
    }

    private static <T extends Comparable<T>> void slice(
            List<T> nums, int start, int end) {

        if (start >= end) {
            return;
        }

        int middle = (start + end) / 2;

        slice(nums, start, middle);
        slice(nums, middle + 1, end);

        merge(nums, start, middle, end);
    }

    private static <T extends Comparable<T>> void merge(
        List<T> nums, int start, int middle, int end) {
        List<T> left = new ArrayList<>(
                nums.subList(start, middle + 1)
        );

        int i = 0;
        int j = middle + 1;

        for (int k = start; i < left.size(); k++) {
            if (j > end || left.get(i).compareTo(nums.get(j)) <= 0) {
                nums.set(k, left.get(i++));
            } else {
                nums.set(k, nums.get(j++));
            }
        }
    }

    @Override
    public void sort(List<Student> students) {
        quickSortByAge(students, 0, students.size() - 1);
        slice(students, 0, students.size() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Student> students = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            students.add(new Student(scanner.next(), scanner.nextInt()));
        }

        new StudentSort().sort(students);

        StringBuilder result = new StringBuilder();

        for (Student student : students) {
            result.append(student.getName())
                    .append(' ')
                    .append(student.getAge())
                    .append('\n');
        }

        System.out.print(result);
    }
}
