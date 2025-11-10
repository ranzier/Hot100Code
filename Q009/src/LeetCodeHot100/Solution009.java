package LeetCodeHot100;

/*
找到字符串中所有字母异位词

给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。

```java
输入: s = "cbaebabacd", p = "abc"
输出: [0,6]
解释:
起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
```
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution009 {
    public static void main(String[] args) {
        String s ="cbaebabacd";
        String p ="abc";

        System.out.println(findAnagrams(s,p));
        System.out.println(findAnagrams2(s,p));
    }

    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result=new ArrayList<>();
        //排除特殊情况：s<p的长度等
        if(s==null||p==null||s.length()<p.length()||s.length()==0||p.length()==0)
            return result;

        char[] ch1=s.toCharArray();
        char[] ch2=p.toCharArray();

        Arrays.sort(ch2); //对字符数组p进行排序

        for(int i=0;i<ch1.length-ch2.length+1;i++){
            //创建一个新的数组存储
            char[] ch3=new char[ch2.length];
            for(int j=0;j<ch2.length;j++){
                ch3[j]=ch1[i+j];
            }
            Arrays.sort(ch3);
            if(Arrays.equals(ch2,ch3)){//证明二者是异位词
                result.add(i);
            }
        }

        return result;
    }

    public static List<Integer> findAnagrams2(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s == null || p == null || s.length() < p.length() || s.length() == 0 || p.length() == 0) {
            return result;
        }

        int[] pCount = new int[26];  // 记录p字符串的字符频率
        int[] windowCount = new int[26];  // 记录滑动窗口的字符频率

        // 填充pCount数组
        for (char c : p.toCharArray()) {
            pCount[c - 'a']++;
        }

        // 滑动窗口
        for (int i = 0; i < s.length(); i++) {
            // 将当前字符加入窗口
            windowCount[s.charAt(i) - 'a']++;

            // 窗口大小超过p的长度，移除窗口左侧字符
            if (i >= p.length()) {
                windowCount[s.charAt(i - p.length()) - 'a']--;
            }

            // 如果窗口大小等于p的长度且频率数组相同，则说明是一个异位词
            if (i >= p.length() - 1 && Arrays.equals(pCount, windowCount)) {
                result.add(i - p.length() + 1);
            }
        }

        return result;
    }


}
