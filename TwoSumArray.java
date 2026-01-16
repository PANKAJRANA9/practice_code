import java.util.*;

/*
Problem Statement:
Given an array of integers nums and an integer target, return the indices
of the two numbers such that they add up to the target.

You may assume that each input has exactly one solution,
and you may not use the same element twice.

Input:
nums = [2, 7, 11, 15]
target = 9

Output:
[0, 1]

Explanation:
nums[0] + nums[1] = 2 + 7 = 9, which equals the target.
Therefore, return indices 0 and 1.
*/
public class TwoSumArray {
    public  static int[] twoSum(int []arr, int target){
        if(arr == null || arr.length < 0) throw new IllegalArgumentException("arr can't be null");//edge case
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length ; i++) {
            int need = target - arr[i];
           if( map.containsKey(need)) { return new int[]{map.get(need),i};}
           map.put(arr[i],i);
        }
        return new int[]{};//no solution found
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15} ,18)));
        System.out.println(Arrays.toString(twoSum(new int[]{} ,18)));
    }

}
