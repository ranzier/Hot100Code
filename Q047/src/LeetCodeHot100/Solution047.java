package LeetCodeHot100;

import java.util.HashMap;

/*
给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并返回其根节点。

```java
输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
输出: [3,9,20,null,null,15,7]
```
 */
public class Solution047 {
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //将中序遍历数组的元素作为key,索引作为value存储在哈希表中
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return buildTree(preorder, 0, preorder.length - 1, 0, inorder.length - 1);
    }

    public TreeNode buildTree(int[] preorder, int preLeft, int preRight, int inLeft, int inRight) {
        //递归终止条件
        if (preLeft > preRight || inLeft > inRight) return null;

        //前序遍历第一个结点一定是根结点，记录此根结点在中序遍历的位置，计算左子树大小
        TreeNode root = new TreeNode(preorder[preLeft]);
        int rootIndex = map.get(preorder[preLeft]);
        int leftSize = rootIndex - inLeft;

        //递归构造左右子树
        TreeNode left = buildTree(preorder, preLeft + 1, preLeft + leftSize, inLeft, rootIndex - 1);
        TreeNode right = buildTree(preorder, preLeft + leftSize + 1, preRight, rootIndex + 1, inRight);

        root.left = left;
        root.right = right;
        return root;
    }
}
