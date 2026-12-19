package Trees;

import java.util.*;

public class FlattenBTtoLL{
    FlattenBTtoLL(){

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

    public void flatten(TreeNode root) {

        if(root == null) return ;
        Queue<TreeNode> queue = new LinkedList<>();

        preOrder(root, queue);

        while(!queue.isEmpty()){
            TreeNode current = queue.poll();

            current.left = null;

            if(!queue.isEmpty()){
                current.right = queue.peek();
            }else{
                current.right = null;
            }
        }
    }

    public void preOrder(TreeNode node, Queue<TreeNode> queue){
        if(node == null) return;

        queue.add(node);
        preOrder(node.left, queue);
        preOrder(node.right, queue);

    }

}