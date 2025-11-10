package LeetCodeHot100;
/*
给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。

```java
输入：head = [1,2,3,4,5], n = 2
输出：[1,2,3,5]
```
 */
public class Solution029 {
    public static void main(String[] args) {

    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 0;
        ListNode p =head;

        //计算链表长度
        while(p!=null){
            count++;
            p=p.next;
        }

        // 处理删除头节点的情况
        if (count == n) {
            return head.next;
        }

        p=head;
        int cur=0;

        // 找到要删除节点的前一个节点
        while (cur < count - n - 1) {
            cur++;
            p = p.next;
        }

        // 删除目标节点
        p.next = p.next.next;
        return head;
    }
}
