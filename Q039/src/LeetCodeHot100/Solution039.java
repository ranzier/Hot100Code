package LeetCodeHot100;
/*
给你一个二叉树的根节点 root ， 检查它是否轴对称。

```java
输入：root = [1,2,2,3,4,4,3]
输出：true
```
 */
public class Solution039 {
    public static void main(String[] args) {

    }

    public boolean isSymmetric(TreeNode root) {
        return fun(root.left, root.right);
    }

    public boolean fun(TreeNode left, TreeNode right) {
        // 如果两个子树都为空，则对称，返回 true
        if (left == null && right == null)
            return true;

        // 如果其中一个子树为空，而另一个不为空，则不对称，返回 false
        if (left == null || right == null)
            return false;

        // 如果两个节点的值不同，则不对称，返回 false
        if (left.val != right.val)
            return false;

        // 递归检查：
        // 1. 左子树的右子树 与 右子树的左子树 是否对称
        // 2. 左子树的左子树 与 右子树的右子树 是否对称
        if (!fun(left.right, right.left) || !fun(left.left, right.right))
            return false;

        return true;
    }
}
