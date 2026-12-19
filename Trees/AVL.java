package Trees;

public class AVL {
    public Node root;
    public AVL(){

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

        return rotate(node);
    }

    public Node rotate(Node node){
        //left weavy
        if(height(node.left) - height(node.right) > 1){
            //Left-Left case - right rotation
            if(height(node.left.left) - height(node.left.right) > 0){
                return rightRotate(node);
            }
            //Left-Right case - left rotation then right rotation
            if(height(node.left.left) - height(node.left.right) < 0){
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        }

        //right weavy
        if(height(node.left) - height(node.right) < -1){
            //Right - Right case - leftRotation
            if(height(node.right.left) - height(node.right.right) < 0 ){
                 return leftRotate(node);
            }

            //Right - Left case - right rotation then left rotation
            if(height(node.right.left) - height(node.right.right) > 0){
                node.right = rightRotate(node.right);
                 return leftRotate(node);
            }
        }
        return node;
    }

    public Node rightRotate(Node p){
        Node c = p.left;
        Node t = c.right;

        c.right = p;
        p.left = t;

        p.height = Math.max(height(p.left), height(p.right)) + 1;
        c.height = Math.max(height(c.left), height(c.right)) + 1;

        return c;
    }

    public Node leftRotate(Node p){
        Node c = p.right;
        Node t = c.left;

        c.left = p;
        p.right = t;

        p.height = Math.max(height(p.left), height(p.right)) + 1;
        c.height = Math.max(height(c.left), height(c.right)) + 1;

        return c;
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

        this.insert(nums[mid]);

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
