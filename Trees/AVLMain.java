package Trees;

public class AVLMain {
    public static void main(String[] args) {
        AVL tree = new AVL();
        tree.populate(new int[] {13,10,5,11,4,8,15,16});
        System.out.println(tree.isBalanced());

        tree.insert(3);
        System.out.println(tree.isBalanced());

        tree.display();

    }
}
