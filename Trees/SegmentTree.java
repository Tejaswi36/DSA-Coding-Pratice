package Trees;

public class SegmentTree {

    Node root;
    private int[] arr;

    private class Node {
        int data;
        int startIdx;
        int endIdx;
        Node left;
        Node right;

        private Node(int startIdx, int endIdx){
            this.startIdx = startIdx;
            this.endIdx = endIdx;
        }
    }

    public SegmentTree(int[] arr){
        this.arr = arr;
        if(arr.length > 0){
            this.root = constructTree(arr, 0, arr.length - 1);
        }    
    }

    public Node constructTree(int[] arr, int start, int end){
        if(start == end){
            Node leaf = new Node(start, end);
            leaf.data = arr[start];
            return leaf;
        }
        Node node = new Node(start, end);
        int mid = (start + end) / 2;
        node.left = constructTree(arr, start, mid);
        node.right = constructTree(arr, mid + 1, end);

        node.data = node.left.data + node.right.data;

        return node;
    }

    public void display(){
        display(root);
    }

    private void display(Node node){
        if(node == null) return;

        System.out.println("[" + node.startIdx + " , " + node.endIdx+ "]" + "Sum : "+ node.data);

        display(node.left);
        display(node.right);
    }

    public int query(int startIdx, int endIdx){
        if(root == null) return 0;
        return query(root, startIdx, endIdx);
    }

    private int query(Node node, int start, int end){
        if(node.startIdx >= start && node.endIdx <= end){
            return node.data;
        }else if(node.startIdx > end || node.endIdx < start){
            return 0;
        }else{
            return query(node.left, start, end) +  query(node.right, start, end);
        }
    }

    public void update(int index, int value){
        if(root == null || index < 0 || index > arr.length - 1){
            System.out.println("The info is invalid..!!");
            return;
        }

        arr[index] = value;
        update(root, index, value);
    }

    private Node update(Node node, int index, int value){
        if(node.startIdx == node.endIdx){
            node.data = value;
            return node;
        }

        int mid = (node.startIdx + node.endIdx ) / 2;

        if(index <= mid){
            node.left = update(node.left, index, value);
        }else{
            node.right = update(node.right, index, value);
        }

        node.data = node.left.data + node.right.data;

        return node;

    }

}
