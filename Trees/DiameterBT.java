package Trees;

public class DiameterBT{
    DiameterBT(){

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

    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }

    public int height(TreeNode node){
        if(node == null){
            return 0;
        }

        int LH = height(node.left);
        int RH = height(node.right);

        diameter = Math.max(diameter, LH + RH);

        return Math.max(LH,RH)+1;

    }
}
