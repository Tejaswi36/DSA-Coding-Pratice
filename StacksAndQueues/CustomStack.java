package StacksAndQueues;
class CustomStack{
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;

    public CustomStack(){
        this(DEFAULT_SIZE);
    }

    public CustomStack(int size){
        this.data = new int[size];
    }

    public boolean push(int item){
        if(isFull()){
            System.out.println("The stack is full, can't push items");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("The stack is Empty, can't pop items");
            return -1;
        }
        int removed = data[ptr];
        ptr--;
        return removed;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("The stack is Empty, don't have peek item");
            return -1;
        }
        return data[ptr];
    }

    public boolean isEmpty(){
        return ptr == -1;
    }

    public boolean isFull(){
        return ptr == data.length - 1;
    }

    public int size(){
        return ptr;
    }

}