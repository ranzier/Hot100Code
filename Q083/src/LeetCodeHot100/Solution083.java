package LeetCodeHot100;
/*
你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。

给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。

```java
输入：[1,2,3,1]
输出：4
解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
     偷窃到的最高金额 = 1 + 3 = 4 。
```
 */
public class Solution083 {
    public static void main(String[] args) {

    }

    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];

        //dp数组：考虑是否偷dp[i]所得的最大值
        int[] dp = new int[nums.length];

        //是否偷dp[0]所得的最大值，这里肯定是要偷的，才能得到最大值
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]); //dp[1]的最大值取决于nums[0]和nums[1]哪个大，偷哪个

        for(int i=2;i<nums.length;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+nums[i]); //递推公式
        }

        return dp[nums.length-1];
    }
}
