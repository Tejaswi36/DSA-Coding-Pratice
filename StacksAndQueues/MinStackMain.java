package StacksAndQueues;

public class MinStackMain {
    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        stack.push(5);

        System.out.println(stack.getMin());

        stack.pop();
        stack.pop();

        System.out.println(stack.getMin());

        
    }
}
