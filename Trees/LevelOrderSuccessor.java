package Trees;

import java.util.*;

public class LevelOrderSuccessor {

    public TreeNode root;

    public LevelOrderSuccessor(){

    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public int levelSuccessor(int value){

        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null) return -1;

        queue.add(root);

        while(!queue.isEmpty()){
            TreeNode currentNode = queue.poll();

            if(currentNode.left != null){
                queue.add(currentNode.left);
            }

            if(currentNode.right != null){
                queue.add(currentNode.right);
            }

            if(currentNode.val == value){
                if(!queue.isEmpty()) return queue.peek().val; 
            }

        }
        return -1;
    }
}
