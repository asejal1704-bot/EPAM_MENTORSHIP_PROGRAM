
package DSA;

import java.util.*;

public class LeetCode_Q1700 {

    public static int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> queue = new LinkedList<>();

        for (int student : students) {
            queue.add(student);
        }

        int index = 0;
        int rotations = 0;

        while (!queue.isEmpty() && rotations < queue.size()) {

            if (queue.peek() == sandwiches[index]) {
                queue.poll();
                index++;
                rotations = 0;
            } 
            else {
                queue.add(queue.poll());
                rotations++;
            }
        }

        return queue.size();
    }

    public static void main(String[] args) {

        int[] students = {1, 1, 0, 0};
        int[] sandwiches = {0, 1, 0, 1};

        System.out.println(countStudents(students, sandwiches));
    }
}
