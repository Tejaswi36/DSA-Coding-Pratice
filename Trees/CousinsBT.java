package Trees;

public class CousinsBT {
    public CousinsBT(){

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

    public boolean isCousins(TreeNode root, int x, int y) {
        
        return level(root,x,0) == level(root,y,0) && (!isSiblings(root,x,y)) ;
    
    }

    public boolean isSiblings(TreeNode node, int x , int y){
        if(node == null) return false;
    
        if (node.left != null && node.right != null) {
            if ((node.left.val == x && node.right.val == y) ||
                (node.left.val == y && node.right.val == x)) {
                return true;
            }
        }
        return isSiblings(node.left, x, y)
                || isSiblings(node.right, x, y);
    }

    public int level(TreeNode node, int x, int len){
        if(node == null) return 0;
        if(node.val == x) return len;

        int l = level(node.left, x, len+1);
        if(l != -1){
            return l;
        }
        return level(node.right, x, len + 1);
    }
}
