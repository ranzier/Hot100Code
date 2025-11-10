package LeetCodeHot100;
/*
给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。

```java
输入：root = [4,2,7,1,3,6,9]
输出：[4,7,2,9,6,3,1]
 */
public class Solution038 {
    public static void main(String[] args) {

    }
    public TreeNode invertTree(TreeNode root) {
        // 如果当前节点为空，则直接返回 null
        if (root == null) return null;

        // 暂存当前节点的左右子节点
        TreeNode left = root.left;
        TreeNode right = root.right;

        // 递归反转右子树，并赋值给当前节点的左子节点
        root.left = invertTree(right);
        // 递归反转左子树，并赋值给当前节点的右子节点
        root.right = invertTree(left);

        return root;
    }
}
