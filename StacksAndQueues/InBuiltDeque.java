package StacksAndQueues;
import java.util.ArrayDeque;
import java.util.Deque;

public class InBuiltDeque {
    public static void main(String[] args) {
        Deque<Integer> deck = new ArrayDeque<>();

        deck.addFirst(8);
        deck.addLast(9);
        deck.addLast(7);
        deck.addFirst(2);

        System.out.println(deck);

        System.out.println(deck.peek());

        System.out.println(deck.remove());

        System.out.println(deck.peekLast());
    }
}
