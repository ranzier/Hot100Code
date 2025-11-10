package LeetCodeHot100;
/*
给定一个二叉树 root ，返回其最大深度。

二叉树的 最大深度 是指从根节点到最远叶子节点的最长路径上的节点数。

```java
输入：root = [3,9,20,null,null,15,7]
输出：3
```
 */
public class Solution037 {
    public static void main(String[] args) {

    }

    public int maxDepth(TreeNode root) {
        // 如果当前节点为空，则返回深度 0
        if (root == null) return 0;

        // 递归计算左子树的最大深度
        int left = maxDepth(root.left);

        // 递归计算右子树的最大深度
        int right = maxDepth(root.right);

        // 当前节点的深度为左右子树深度的较大值 + 1
        return Math.max(left, right) + 1;
    }
}
