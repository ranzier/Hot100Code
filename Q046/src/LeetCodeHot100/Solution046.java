package LeetCodeHot100;
/*
给你二叉树的根结点 root ，请你将它展开为一个单链表：

* 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
* 展开后的单链表应该与二叉树 先序遍历 顺序相同。

```java
输入：root = [1,2,5,3,4,null,6]
输出：[1,null,2,null,3,null,4,null,5,null,6]
```
 */
public class Solution046 {
    // cur 记录上一个访问的节点
    TreeNode cur = null;

    public void flatten(TreeNode root) {

        if (root == null) return;

        // 先保存左、右子树（因为后面会修改 root.left 和 root.right）
        TreeNode left = root.left;
        TreeNode right = root.right;

        // 如果 cur 不为空，说明已经处理过前一个节点
        if (cur != null) {
            cur.left = null;  // 断开左子树
            cur.right = root; // 让上一个节点的右子树指向当前节点
        }

        // 更新 cur 为当前节点
        cur = root;

        // 递归处理左子树
        flatten(left);
        // 递归处理右子树
        flatten(right);
    }
}
