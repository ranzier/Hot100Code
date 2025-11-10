package LeetCodeHot100;
/*
给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。

```java
输入：head = [1,2,3,4,5]
输出：[5,4,3,2,1]
```
 */
public class Solution023 {
    public static void main(String[] args) {
        ListNode head =new ListNode(1);
        ListNode head1 =reverseList(head);
        while(head1!=null){
            System.out.println(head1.val);
            head1=head1.next;
        }

    }
    public static ListNode reverseList(ListNode head) {
        ListNode newHead = null; // 反转后的链表头
        ListNode curr = head; // 当前遍历的节点

        while (curr != null) {
            ListNode nextTemp = curr.next; // 记录下一个节点
            curr.next = newHead; // 反转当前节点指针
            newHead = curr; // `prev` 前进
            curr = nextTemp; // `curr` 前进
        }

        return newHead; // `prev` 是反转后的头节点
    }

    public ListNode reverseList2(ListNode head) {
        //head->1 -> 2 -> 3 -> 4 -> 5
        if (head == null || head.next == null) {
            return head;
        }


        //                  HEAD->1
        //                        ↓
        //newHead->5 -> 4 -> 3 -> 2
        ListNode newHead = reverseList(head.next);


        //                 HEAD-> 1
        //                        ↑↓
        //newHead->5 -> 4 -> 3 -> 2
        head.next.next = head;


        //                 HEAD->1
        //                        ↑
        //newHead->5 -> 4 -> 3 -> 2
        head.next = null;


        //newHead->5 -> 4 -> 3 -> 2 ->1
        return newHead;
    }

}
