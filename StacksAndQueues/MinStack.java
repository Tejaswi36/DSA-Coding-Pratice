package StacksAndQueues;
import java.util.*;
public class MinStack{
    protected Stack<Integer> stack;
    protected Stack<Integer> minimum;

    public MinStack(){
        stack = new Stack<>();
        minimum = new Stack<>();
    }

    public void push(int item){
        stack.push(item);
        if(minimum.isEmpty() || item <= minimum.peek()){
            minimum.push(item);
        }
    }

    public int pop(){
        if(stack.peek().equals(minimum.peek())){
            minimum.pop();
        }
        return stack.pop();
    }

    public int top(){
        return stack.peek();
    }

    public int getMin(){
        return minimum.peek();
    }
}