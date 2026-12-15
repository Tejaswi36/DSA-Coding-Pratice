package Trees;

public class BST {
    public Node root;
    public BST(){

    }

    public static class Node{
        public int value;
        public int height;
        public Node left;
        public Node right;

        public Node(int value){
            this.value = value;
        }

        public int getValue(){
            return value;
        }
    }

    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty(){
        if(root == null){
            return true;
        }
        return false;
    }

    public void insert(int value){
        root = insert(value, root);
    }

    public Node insert(int value, Node node) {
        if(node == null){
            node = new Node(value);
            return node;
        }

        if(value < node.getValue()){
            node.left = insert(value, node.left);
        }

        if(value > node.getValue()){
            node.right = insert(value, node.right); 
        }

        node.height = Math.max(height(node.left) , height(node.right)) + 1;

        return node;
    }

    public void populate(int[] nums){
        for(int i = 0; i < nums.length; i++){
            insert(nums[i]);
        }
    }

    public void populateSorted(int[] nums){
        populateSorted(nums, 0, nums.length);
    }

    public void populateSorted(int[] nums, int start, int end){
        if(start >= end){
            return;
        }
        int mid = (start + end) / 2;

        this.insert(mid);

        populateSorted(nums, start, mid);
        populateSorted(nums, mid + 1, end);
    }

    public boolean isBalanced(){
        return isBalanced(root);
    }

    public boolean isBalanced(Node node){
        if(node == null){
            return true;       
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && isBalanced(node.left) && isBalanced(node.right) ;
    }

    public void display(){
        display(root, "Root Node : ");
    }

    public void display(Node node, String msg){
        if(node == null) return;
        System.out.println(msg + node.getValue());
        display(node.left, "Left of "+node.getValue()+ " : ");
        display(node.right, "Right of "+ node.getValue()+ " : ");
    }
    
}
