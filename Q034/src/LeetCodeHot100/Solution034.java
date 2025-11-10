package LeetCodeHot100;

import java.util.Comparator;
import java.util.PriorityQueue;

/*
给你一个链表数组，每个链表都已经按升序排列。

请你将所有链表合并到一个升序链表中，返回合并后的链表。

```java
输入：lists = [[1,4,5],[1,3,4],[2,6]]
输出：[1,1,2,3,4,4,5,6]
解释：链表数组如下：
[
  1->4->5,
  1->3->4,
  2->6
]
将它们合并到一个有序链表中得到。
1->1->2->3->4->4->5->6
```
 */
public class Solution034 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0)
            return null;

        int k = lists.length;
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        PriorityQueue<ListNode> pq = new PriorityQueue<>(k, new Comparator<ListNode>() {
            @Override
            public int compare(ListNode o1, ListNode o2) { //重写比较器
                return o1.val - o2.val;
            }
        });

        //先把k个链表的头结点放进优先级队列中
        for (ListNode head : lists) {
            if (head != null) {
                pq.offer(head);
            }
        }

        //将最小的结点弹出来并连接到有序链表后，将弹出来的结点的下一个结点入队
        while (!pq.isEmpty()) {
            ListNode minNode = pq.poll();
            cur.next = minNode;
            cur = cur.next;

            if (minNode.next != null)
                pq.offer(minNode.next);
        }

        return dummy.next;
    }
}
