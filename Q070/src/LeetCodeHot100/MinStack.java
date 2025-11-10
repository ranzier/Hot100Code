package LeetCodeHot100;

public class MinStack {
    // 头节点，始终指向栈顶
    Node head;

    public MinStack() {
        head = null; // 栈初始化为空
    }

    public void push(int val) {
        // 如果栈为空，则新节点的 min 值就是 val 本身
        if (head == null) {
            head = new Node(val, val);
            return;
        }

        // 如果栈非空，新节点的 min 取当前值与前一个 min 的较小值
        head = new Node(val, Math.min(val, head.min), head);
    }

    public void pop() {
        head = head.next; // 直接指向下一个节点，删除当前栈顶
    }

    public int top() {
        return head.val;
    }

    public int getMin() {
        return head.min;
    }

    //创建一个链表内部类
    class Node {
        int val;
        int min;
        Node next;

        // 构造方法（用于创建栈底节点）
        public Node(int val, int min) {
            this.val = val;
            this.min = min;
            this.next = null;
        }

        // 构造方法（用于创建普通节点，包含 next 指针）
        public Node(int val, int min, Node next) {
            this.val = val;
            this.min = min;
            this.next = next;
        }
    }
}

