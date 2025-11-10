package LeetCodeHot100;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。

```java
输入：root = [1,2,3,null,5,null,4]
输出：[1,3,4]
```
 */
public class Solution045 {
    public List<Integer> rightSideView(TreeNode root) {
        if(root==null) return new ArrayList<>();

        List<Integer> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        //层序遍历
        while(!queue.isEmpty()){
            int size = queue.size();

            while(size>0){
                TreeNode node = queue.poll();

                if(node.left!=null)
                    queue.offer(node.left);
                if(node.right!=null)
                    queue.offer(node.right);

                size--;

                //返回每层的最后一个结果，也就是最右边的结点
                if(size==0) res.add(node.val);
            }

        }
        return res;
    }
}
