
package algorithms;

import model.Student;
import java.util.ArrayList;

public class BubbleSort {

    public static void sort(ArrayList<Student> students) {

        int n = students.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                String name1 = students.get(j).getFirstName();
                String name2 = students.get(j + 1).getFirstName();

                if (name1.compareToIgnoreCase(name2) > 0) {

                    Student temp = students.get(j);

                    students.set(j, students.get(j + 1));

                    students.set(j + 1, temp);
                }
            }
        }
    }
}
