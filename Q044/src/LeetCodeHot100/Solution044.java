package LeetCodeHot100;


/*
给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（从 1 开始计数）。

```java
输入：root = [3,1,4,null,2], k = 1
输出：1
```
 */
public class Solution044 {
    private int count = 0; // 记录当前访问的节点数量
    private int result = 0; // 记录最终结果

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    private void inorder(TreeNode node, int k) {
        if (node == null) return;

        inorder(node.left, k); // 递归左子树

        count++; // 访问当前节点
        if (count == k) {
            result = node.val;
            return;
        }

        inorder(node.right, k); // 递归右子树
    }
}
