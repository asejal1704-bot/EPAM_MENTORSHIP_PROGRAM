
package DSA;

import java.util.*;

public class LeetCode_Q933 {

    Queue<Integer> queue;

    public LeetCode_Q933() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {

        queue.add(t);

        while (queue.peek() < t - 3000) {
            queue.poll();
        }

        return queue.size();
    }

    public static void main(String[] args) {

        LeetCode_Q933 counter = new LeetCode_Q933();

        System.out.println(counter.ping(1));
        System.out.println(counter.ping(100));
        System.out.println(counter.ping(3001));
        System.out.println(counter.ping(3002));
    }
}
