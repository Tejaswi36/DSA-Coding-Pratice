package StacksAndQueues;
public class QueueMain {
    public static void main(String[] args) {
        CustomQueue queue = new CustomQueue(5);
        queue.insert(8);
        queue.insert(7);
        queue.insert(6);
        queue.insert(5);
        queue.insert(4);

        System.out.println(queue.isFull());

        System.out.println(queue.isEmpty());

        System.out.println(queue.peek());

        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
    }
}
