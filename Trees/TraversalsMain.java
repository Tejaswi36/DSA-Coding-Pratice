package Trees;

public class TraversalsMain {
    public static void main(String[] args) {
        Traversals tree = new Traversals();
        tree.populate(new int[] {10,5,3,2,8,20});
        tree.preOrder();

        System.out.println();
        tree.inOrder();

        System.out.println();
        tree.postOrder();
    }
}
