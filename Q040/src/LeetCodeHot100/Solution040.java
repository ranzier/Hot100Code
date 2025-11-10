package LeetCodeHot100;

/*
给你一棵二叉树的根节点，返回该树的 直径 。

二叉树的 直径 是指树中任意两个节点之间最长路径的 长度 。这条路径可能经过也可能不经过根节点 root 。

两节点之间路径的 长度 由它们之间边数表示。

```java
输入：root = [1,2,3,4,5]
输出：3
解释：3 ，取路径 [4,2,1,3] 或 [5,2,1,3] 的长度。
```
 */
public class Solution040 {

    // 设置全局变量 max，保存二叉树的最大直径长度
    int max = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        maxDepth(root);
        return max;
    }

    // 计算以当前节点为根的最大深度，同时更新最大直径
    public int maxDepth(TreeNode root) {
        // 如果当前节点是叶子节点，则返回深度为0（从叶子到自身路径长度为0）
        if (root.left == null && root.right == null)
            return 0;

        int left = 0, right = 0;

        // 计算左子树的最大深度
        if (root.left != null) {
            left = maxDepth(root.left) + 1; // 由于路径是以边为单位，所以+1
        }
        // 计算右子树的最大深度
        if (root.right != null) {
            right = maxDepth(root.right) + 1;
        }

        // 计算当前节点的直径（左子树深度 + 右子树深度）
        int currentLength = left + right;

        // 更新全局变量 max
        if (currentLength > max)
            max = currentLength;

        // 返回当前节点的最大深度（用于递归计算父节点的深度）
        return Math.max(left, right);
    }

}
