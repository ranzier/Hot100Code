package LeetCodeHot100;

import java.util.HashMap;
import java.util.Map;

/*
给你一个长度为 n 的链表，每个节点包含一个额外增加的随机指针 random ，该指针可以指向链表中的任何节点或空节点。

构造这个链表的 深拷贝。 深拷贝应该正好由 n 个 全新 节点组成，其中每个新节点的值都设为其对应的原节点的值。新节点的 next 指针和 random 指针也都应指向复制链表中的新节点，并使原链表和复制链表中的这些指针能够表示相同的链表状态。复制链表中的指针都不应指向原链表中的节点 。

例如，如果原链表中有 X 和 Y 两个节点，其中 X.random --> Y 。那么在复制链表中对应的两个节点 x 和 y ，同样有 x.random --> y 。

返回复制链表的头节点。

用一个由 n 个节点组成的链表来表示输入/输出中的链表。每个节点用一个 [val, random_index] 表示：

val：一个表示 Node.val 的整数。
random_index：随机指针指向的节点索引（范围从 0 到 n-1）；如果不指向任何节点，则为  null 。
你的代码 只 接受原链表的头节点 head 作为传入参数。

```java
输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
```
 */
public class Solution032 {
    public static void main(String[] args) {

    }

    public Node copyRandomList(Node head) {
        if (head == null) return null; // 若链表为空，则直接返回 null

        // 创建 HashMap，用于保存旧节点与新节点的对应关系
        Map<Node, Node> map = new HashMap<>();

        // 1. 通过 next 指针创建出新链表，并建立旧节点到新节点的映射关系
        Node newHead = new Node(head.val); // 复制头节点
        Node newNode = newHead, oldNode = head.next; // newNode 指向新链表，oldNode 遍历旧链表
        map.put(head, newHead); // 记录头节点映射关系
        map.put(null, null); // 处理 random 指向 null 的情况

        while (oldNode != null) { // 遍历旧链表，复制所有节点
            Node tempNode = new Node(oldNode.val); // 创建新节点
            newNode.next = tempNode; // 连接新节点
            newNode = newNode.next; // 移动新链表指针
            map.put(oldNode, newNode); // 记录映射关系
            oldNode = oldNode.next; // 继续遍历旧链表
        }

        // 2. 复制 random 指针
        oldNode = head;
        newNode = newHead;
        while (oldNode != null) {
            newNode.random = map.get(oldNode.random); // 通过 map 获取对应的新节点并赋值
            newNode = newNode.next; // 移动到下一个新节点
            oldNode = oldNode.next; // 移动到下一个旧节点
        }

        return newHead; // 返回新链表的头节点
    }

}
