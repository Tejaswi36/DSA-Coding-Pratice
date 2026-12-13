package StacksAndQueues;
public class CircularQueueMain {
    public static void main(String[] args) {
        CustomCircularQueue CQueue = new CustomCircularQueue(5);
        CQueue.insert(8);
        CQueue.insert(9);
        CQueue.insert(19);
        CQueue.insert(20);
        CQueue.insert(35);

        System.out.println(CQueue.isFull());

        System.out.println(CQueue.peek());

        System.out.println(CQueue.remove());

        System.out.println(CQueue.isFull());

        CQueue.insert(78);

        System.out.println(CQueue.peek());
    }
}
