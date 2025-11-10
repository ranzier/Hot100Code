package LeetCodeHot100;
/*
将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。

```java
输入：l1 = [1,2,4], l2 = [1,3,4]
输出：[1,1,2,3,4,4]
```
 */
public class Solution027 {
    public static void main(String[] args) {

    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        ListNode p, q;
        if (list1.val <= list2.val) {
            p = list1;
            q = list2;
        } else {
            p = list2;
            q = list1;
        }

        ListNode head = p; // 记录头节点

        while (p.next != null && q != null) {
            if (q.val < p.next.val) {
                ListNode temp = q.next; // 记录 q 的下一个节点
                q.next = p.next; // 让 q 插入到 p 之后
                p.next = q; // 连接 p 和 q
                q = temp; // 移动 q
            }
            p = p.next; // 继续遍历 p
        }

        // 当 p.next 为空，说明 p 遍历到最后一个节点，需要连接 q
        if (q != null) {
            p.next = q;
        }

        return head;
    }

}
