package LeetCodeHot100;
/*
二叉树中的 路径 被定义为一条节点序列，序列中每对相邻节点之间都存在一条边。同一个节点在一条路径序列中 至多出现一次 。该路径 至少包含一个 节点，且不一定经过根节点。

路径和 是路径中各节点值的总和。
给你一个二叉树的根节点 root ，返回其 最大路径和 。

```java
输入：root = [1,2,3]
输出：6
解释：最优路径是 2 -> 1 -> 3 ，路径和为 2 + 1 + 3 = 6
```
 */
public class Solution050 {
    // 定义一个全局变量 maxPathSum，用于存储最大路径和
    int maxPathSum = 0;

    public int maxPathSum(TreeNode root) {
        // 如果当前节点为空，则返回 0（递归终止条件）
        if (root == null) return 0;

        // 递归计算左子树的最大贡献值，如果小于 0，则不计入路径和
        int left = Math.max(0, maxPathSum(root.left));
        // 递归计算右子树的最大贡献值，如果小于 0，则不计入路径和
        int right = Math.max(0, maxPathSum(root.right));

        // 更新全局最大路径和，路径可以是 left + root.val + right（当前节点作为路径顶点）
        maxPathSum = Math.max(maxPathSum, left + right + root.val);

        // 返回当前子树的最大贡献值，路径只能选择左子树或右子树（不能同时选左右子树，否则路径会断裂）
        return Math.max(left, right) + root.val;
    }

}
