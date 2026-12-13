package StacksAndQueues;
import java.util.*;
class InBuiltQueue{
    public static void main(String[] args){
        Queue<Integer> queue = new LinkedList<>();
        queue.add(8);
        queue.add(9);
        queue.add(7);
        queue.add(2);

        System.out.println(queue);

       /*  System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());

        System.out.println(queue);*/

        System.out.println(queue.peek());
    }
}