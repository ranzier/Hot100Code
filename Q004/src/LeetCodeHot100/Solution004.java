package LeetCodeHot100;

/*给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
请注意 ，必须在不复制数组的情况下原地对数组进行操作。

示例 1:
输入: nums = [0,1,0,3,12]
输出: [1,3,12,0,0]
*/
public class Solution004 {
    public static void main(String[] args) {
        int[] nums = {0,1,0,3,0,12};
        moveZeroes(nums);
        for (int i = 0; i < nums.length; i++) {
            System.out.println(nums[i]);
        }
    }

    public static void moveZeroes(int[] nums) {
        for(int i=0,j=-1;i<nums.length;i++){
            if(nums[i]!=0){
                j++;
                int tmp=nums[i];
                nums[i]=nums[j];
                nums[j]=tmp;
            }
        }
    }

    public static void moveZeroes2(int[] nums) {
        int j = 0; // j 记录非零元素该存放的位置
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j++] = nums[i]; // 把非零元素依次放入左侧
            }
        }
        // 将剩余的部分填充 0
        while (j < nums.length) {
            nums[j++] = 0;
        }
    }
}
