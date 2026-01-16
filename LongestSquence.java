import java.util.*;
/**
 * 7. Longest Consecutive Sequence
 *         Logic: expand only from sequence start
 */
public class LongestSquence {
    public  static  int longestConsecutive(int[] nums) {
        if(nums == null || nums.length ==0 ) return 0;
        Set<Integer> set = new HashSet<>();
     for(int n : nums) set.add(n);
     int max=0;
        for (int n :set) {
            if(!set.contains(n-1)){
                int cur =n, len =1;
                while(set.contains(cur+1)){
                    System.out.print(cur+","); // for print the squence
                   cur++;
                    len++;
                }
                max = Math.max(max,len);
            }
        }
    return max;
    }

    public static void main(String[] args) {
        int[] arr1 = {100, 4, 200, 1, 3, 2};
        System.out.println(longestConsecutive(arr1)); // 4  (1,2,3,4)

        int[] arr2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println(longestConsecutive(arr2)); // 9  (0..8)

        int[] arr3 = {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6};
        System.out.println(longestConsecutive(arr3)); // 7  (-1..5)

        int[] arr4 = {};
        System.out.println(longestConsecutive(arr4)); // 0

         int[] arr5 = {1};
        System.out.println(longestConsecutive(arr5)); // 1
    }
}
