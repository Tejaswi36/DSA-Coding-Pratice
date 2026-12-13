package StacksAndQueues;
public class CustomCircularQueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    int front = 0;
    int end = 0;
    int size = 0;

    public CustomCircularQueue(){
        this(DEFAULT_SIZE);
    }

    public CustomCircularQueue(int size){
        this.data = new int[size];
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == data.length;
    }

    public boolean insert(int item){
        if(isFull()){
            System.out.print("Queue is full..");
            return false;
        }
        data[end++] = item;
        end = end % data.length;
        size++;
        return true;
    }

    public int remove(){
        if(isEmpty()){
            System.out.print("Queue is Empty..");
            return -1;
        }
        int removed = data[front++];
        front = front % data.length;
        size--;
        return removed;
    }

    public int peek(){
        return data[front];
    }
}
