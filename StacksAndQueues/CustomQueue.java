package StacksAndQueues;
public class CustomQueue {
    private int[] data;
    private static final int DEFAULT_SIZE = 10;
    int end = 0;

    public CustomQueue(){
        this(DEFAULT_SIZE);
    }

    public CustomQueue(int size){
        this.data = new int[size];
    }

    public boolean insert(int item){
        if(isFull()){
            System.out.println("The queue is full...");
            return false;
        }
        data[end] = item;
        end++;
        return true;
    }

    public int remove(){
        if(isEmpty()){
            System.out.println("The queue is empty..");
            return -1;
        }
        int removed = data[0];
        for(int i = 1; i < end ; i++){
            data[i-1] = data[i];
        }
        end--;
        return removed;
    }

    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return data[0];
    }

    public int size(){
        return data.length;
    }

    public boolean isEmpty(){
        return end == 0;
    }

    public boolean isFull(){
        return end == data.length; 
    }
    
}
