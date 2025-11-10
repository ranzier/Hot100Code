package LeetCodeHot100;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
给你二叉树的根节点 root ，返回其节点值的 层序遍历 。 （即逐层地，从左到右访问所有节点）。

```java
输入：root = [3,9,20,null,null,15,7]
输出：[[3],[9,20],[15,7]]
```
 */
public class Solution041 {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<List<Integer>>();

        //创建一个队列用来保存当前层的元素
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        List<List<Integer>> res = new ArrayList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            //list用来保存当前元素
            List<Integer> list = new ArrayList<>();
            while (size > 0) {

                TreeNode node = queue.poll();

                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);

                list.add(node.val);

                size--;
            }

            res.add(list);
        }
        return res;
    }
}
