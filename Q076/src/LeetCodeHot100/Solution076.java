package LeetCodeHot100;

import java.util.Comparator;
import java.util.PriorityQueue;

/*
中位数是有序整数列表中的中间值。如果列表的大小是偶数，则没有中间值，中位数是两个中间值的平均值。

* 例如 arr = [2,3,4] 的中位数是 3 。
* 例如 arr = [2,3] 的中位数是 (2 + 3) / 2 = 2.5 。
实现 MedianFinder 类:
* MedianFinder() 初始化 MedianFinder 对象。
* void addNum(int num) 将数据流中的整数 num 添加到数据结构中。
* double findMedian() 返回到目前为止所有元素的中位数。与实际答案相差 10-5 以内的答案将被接受。

```java
输入
["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
[[], [1], [2], [], [3], []]
输出
[null, null, null, 1.5, null, 2.0]

 */
public class Solution076 {
    class MedianFinder {
        PriorityQueue<Integer> minHeap;
        PriorityQueue<Integer> maxHeap;

        public MedianFinder() {
            minHeap = new PriorityQueue<>();
            // 使用自定义比较器，降序排列
            maxHeap = new PriorityQueue<>((a, b) -> b - a);
        }

        public void addNum(int num) {
            // 先将新元素添加到大根堆
            maxHeap.offer(num);
            // 把大根堆的最大值移动到小根堆，保证 minHeap 存储较大的一半数据
            minHeap.offer(maxHeap.poll());

            // 如果小根堆的大小大于大根堆，则需要调整，保持 maxHeap >= minHeap
            if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }

        public double findMedian() {
            // 若两个堆大小相等，说明总元素个数是偶数，取两个堆顶元素的平均值
            if (minHeap.size() == maxHeap.size()) {
                return (minHeap.peek() + maxHeap.peek()) / 2.0;
            }
            // 若大根堆元素较多，说明总数是奇数，中位数是大根堆的堆顶元素
            else {
                return maxHeap.peek();
            }
        }
    }
}
