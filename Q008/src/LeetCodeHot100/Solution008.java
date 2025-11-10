package LeetCodeHot100;

/*
给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。

输入: s = "abcabcbb"
输出: 3
解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 */


import java.util.ArrayList;
import java.util.List;

public class Solution008 {
    public static void main(String[] args) {
        String s="abcabcbb";
       System.out.println(lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        if(s==null||s.length()==0)
            return 0;
        else if(s.length()==1)
            return 1;

        int maxSubstringLength = 0;

        //创建一个新的字符数组用来存储子串
        List<Character> chars = new ArrayList<Character>();
        chars.add(s.charAt(0));

        for(int i=1;i<s.length();i++){
            if(chars.contains(s.charAt(i))){ //如果集合中已经存在了当前字符
                if(maxSubstringLength<chars.size()){
                    maxSubstringLength = chars.size();
                }

                // 移除重复字符及其之前的所有字符
                int index = chars.indexOf(s.charAt(i)); // 找到重复字符的位置
                for (int j = 0; j <= index; j++) {
                    chars.remove(0); // 始终移除第一个元素
                }

            }
            chars.add(s.charAt(i));
        }
        if(maxSubstringLength<chars.size()){
            maxSubstringLength = chars.size();
        }
        return maxSubstringLength;
    }

}











