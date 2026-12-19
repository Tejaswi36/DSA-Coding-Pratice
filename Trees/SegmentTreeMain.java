package Trees;

public class SegmentTreeMain {
    public static void main(String[] args) {
        int[] arr = {3,8,7,6,-2,-8,4,7};
        SegmentTree tree = new SegmentTree(arr);
        //tree.constructTree(arr, 0, arr.length-1);

        //tree.display();

        System.out.print(tree.query(2, 6));

        tree.update(3, 14);
        tree.display();

    }
}
