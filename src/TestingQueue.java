import java.util.LinkedList;
import java.util.Queue;

public class TestingQueue {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.add(5);
        queue.add(6);
        queue.add(7);
        queue.add(8);
        System.out.println(queue);
        queue.remove(1);
        queue.remove(4);
        System.out.println(queue);

    }

}
