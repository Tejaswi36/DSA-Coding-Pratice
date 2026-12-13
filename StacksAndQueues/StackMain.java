package StacksAndQueues;
class StackMain{
    public static void main(String[] args){
        /*
        CustomStack stack = new CustomStack(5);
 
        stack.push(8);
        stack.push(9);
        stack.push(6);
        stack.push(5);
        stack.push(2);

        System.out.println(stack.push(1));

        System.out.println(stack.pop());

        System.out.println(stack.peek());

        */

        DynamicStack stack = new DynamicStack();
        stack.push(8);
        stack.push(9);
        stack.push(6);
        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(9);
        stack.push(6);
        stack.push(5);
        stack.push(2);


        System.out.println(stack.push(1));

        System.out.println(stack.pop());

        System.out.println(stack.peek());

    }
}