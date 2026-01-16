import java.util.Arrays;
import java.util.*;

/*
Problem Statement:
Given an array of strings, group the strings that are anagrams of each other.
An anagram is a word formed by rearranging the letters of another word.

Input:
String[] strs = {"cab", "abc", "efg", "bac"};

Output:
[
  ["cab", "abc", "bac"],
  ["efg"]
]

Explanation:
"cab", "abc", and "bac" contain the same characters, so they belong to one group.
"efg" has no group single element*/
public class GroupAnagram {
    public static List<List<String>> groupAnagram(String[] strs){
        Map<String,List<String>> map = new HashMap<>();
        for (String s: strs){
            char []arr = s.toCharArray();
            Arrays.sort(arr);
            String key= new String(arr);
            map.computeIfAbsent(key, x-> new ArrayList<>()).add(s);
        }
        System.out.println(map);// if print key value both {abc=[cab, abc, bac], efg=[efg]}
        return new ArrayList<>(map.values()); // [[cab, abc, bac], [efg]]
    }
    public static void main(String[] args) {
        String[] strs = {"cab", "abc", "efg", "bac"};
        System.out.println(groupAnagram(strs));
       // System.out.println(Arrays.deepToString(groupAnagram(Strs)));
    }
}
