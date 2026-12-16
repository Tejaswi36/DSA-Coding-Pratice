package Trees;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class ZigZagLevelOrder {
    
    public ZigZagLevelOrder(){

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

    public List<List<Integer>> zigzagLevelOrder(TreeNode root){
        List<List<Integer>> result = new ArrayList<>();
        Deque<TreeNode> deque = new LinkedList<>();
        boolean reverse = false;

        if(root == null){
            return result;
        }

        deque.add(root);

        while(!deque.isEmpty()){
            int levelSize = deque.size();
            List<Integer> currentLevel = new ArrayList<>(levelSize);
            if(!reverse){
                for(int i = 0 ; i < levelSize ; i++){
                    TreeNode currentNode = deque.pollFirst();
                    currentLevel.add(currentNode.val);

                    if(currentNode.left != null){
                        deque.addLast(currentNode.left);
                    }

                    if(currentNode.right != null){
                        deque.addLast(currentNode.right);
                    }
                }
                result.add(currentLevel);
                reverse = true;
            }else{
                for(int i = 0 ; i < levelSize ; i++){
                    TreeNode currentNode = deque.pollLast();
                    currentLevel.add(currentNode.val);

                    if(currentNode.right != null){
                        deque.addFirst(currentNode.right);
                    }

                    if(currentNode.left != null){
                        deque.addFirst(currentNode.left);
                    }

                }
                result.add(currentLevel);
                reverse = false;
            }

        }
        return result;
    }
}

