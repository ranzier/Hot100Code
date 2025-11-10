package LeetCodeHot100;

/*
字母异位词分组
给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。

字母异位词 是由重新排列源单词的所有字母得到的一个新单词。
输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
 */
import java.util.*;

public class Solution002 {
    public static void main(String[] args) {
        String[] strs = new String[]{"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs));
        System.out.println(groupAnagrams2(strs));
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();

        // 将第一个元素放入第一个分组
        List<String> firstGroup = new ArrayList<>();
        firstGroup.add(strs[0]);
        ans.add(firstGroup);

        // 遍历剩余的字符串
        for (int i = 1; i < strs.length; i++) {
            boolean found = false; // 标记是否找到匹配的分组

            for (List<String> group : ans) {
                if (isSameWords(strs[i], group.get(0))) { // 和已有分组的第一个元素比较
                    group.add(strs[i]);
                    found = true;
                    break; // 找到匹配的分组后跳出
                }
            }

            // 如果没有找到匹配的分组，则创建新的分组
            if (!found) {
                List<String> newList = new ArrayList<>();
                newList.add(strs[i]);
                ans.add(newList);
            }
        }
        return ans;
    }

    // 判断两个字符串是否是异位词
    public static boolean isSameWords(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1, ch2);
    }

    public static List<List<String>> groupAnagrams2(String[] strs) {
        //判断是否为空
        if(strs==null||strs.length==0){
            return new ArrayList<>();
        }

        //使用HashMap，键保存字符串，值保存对应的集合
        Map<String, List<String>> map = new HashMap<>();

        //遍历每个字符串
        for(String s:strs){
            char[] ch = s.toCharArray();
            //将字符串重新排序
            Arrays.sort(ch);
            String key = String.valueOf(ch);

            //如果map集合中不包含这个字符串，就创建一个新的集合
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            //在对应集合中添加新元素(字符串)
            map.get(key).add(s);
        }
        //返回遍历map的所有值
        return new ArrayList<>(map.values());
    }
}
