package Trees;

public class BSTMain {
    public static void main(String[] args) {
        BST tree = new BST();

        /*System.out.println(tree.isEmpty());
        tree.insert(15);
        tree.insert(10);
        tree.insert(20);

        tree.display();
        System.out.println(tree.isBalanced());

        tree.insert(5);
        tree.insert(12);

        tree.display();
        System.out.println(tree.isBalanced());
        
        tree.insert(1);

        tree.display();
        System.out.println(tree.isBalanced());*/

        tree.populateSorted(new int[] {1,2,3,4,5,6,7,8,9,10});
        tree.display();

        System.out.println(tree.isBalanced());
    }
}
