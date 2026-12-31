
package algorithms;

import model.Student;
import java.util.ArrayList;

public class BinarySearch {

    public static Student search(
            ArrayList<Student> students, int studentId) {

        int low = 0;
        int high = students.size() - 1;

        while (low <= high) {

            int middle = low + (high - low) / 2;

            int currentId =
                    students.get(middle).getStudentId();

            if (currentId == studentId) {
                return students.get(middle);
            }

            if (currentId < studentId) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return null;
    }
}
