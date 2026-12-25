package bintree;

public class 二叉树的最大深度 {
    int len = 0;
    int maxLen = 0;
    public int maxDepth(TreeNode root) {
        dfs(root);
        return maxLen;
    }

    public void dfs(TreeNode root) {
        if (root == null) {
            if (len > maxLen) {
                maxLen = len;
            }
            return;
        }
        len++;
        dfs(root.left);
        dfs(root.right);
        len--;
    }
}
