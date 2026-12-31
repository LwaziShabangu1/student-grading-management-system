
package algorithms;

import model.Student;
import java.util.ArrayList;

public class MergeSort {

    public static void sort(ArrayList<Student> students) {

        if (students.size() <= 1) {
            return;
        }

        int middle = students.size() / 2;

        ArrayList<Student> left =
                new ArrayList<Student>(students.subList(0, middle));

        ArrayList<Student> right =
                new ArrayList<Student>(
                    students.subList(middle, students.size()));

        sort(left);
        sort(right);

        merge(students, left, right);
    }

    private static void merge(
            ArrayList<Student> students,
            ArrayList<Student> left,
            ArrayList<Student> right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.size() && j < right.size()) {

            String leftName = left.get(i).getFirstName();
            String rightName = right.get(j).getFirstName();

            if (leftName.compareToIgnoreCase(rightName) <= 0) {

                students.set(k, left.get(i));
                i++;

            } else {

                students.set(k, right.get(j));
                j++;
            }

            k++;
        }

        while (i < left.size()) {
            students.set(k, left.get(i));
            i++;
            k++;
        }

        while (j < right.size()) {
            students.set(k, right.get(j));
            j++;
            k++;
        }
    }
}
