package LeetCodeHot100;
/*
给定一个包含红色、白色和蓝色、共 n 个元素的数组 nums ，原地 对它们进行排序，使得相同颜色的元素相邻，并按照红色、白色、蓝色顺序排列。

我们使用整数 0、 1 和 2 分别表示红色、白色和蓝色。

必须在不使用库内置的 sort 函数的情况下解决这个问题。

```java
输入：nums = [2,0,2,1,1,0]
输出：[0,0,1,1,2,2]
```
 */
public class Solution098 {
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        sortColors(nums);
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }

    public static void sortColors(int[] nums) {
        //x,y记录0和2的位置
        int x = 0, y = nums.length - 1;

        for (int i = 0; i < nums.length; i++) {
            //如果当前元素是0，把它放到数组开头位置
            if (nums[i] == 0 && i > x) {
                nums[i] = nums[x];
                nums[x] = 0;
                x++;
                i--;
            }

            //如果当前元素是2，把它放到数组结尾位置
            if (nums[i] == 2 && i < y) {
                nums[i] = nums[y];
                nums[y] = 2;
                y--;
                i--;
            }
        }
    }
}
