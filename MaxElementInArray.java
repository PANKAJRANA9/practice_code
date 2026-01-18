import java.util.*;

public class MaxElementInArray {
    public  static int majorityElement(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int n : nums){
            map.put(n, map.getOrDefault(n,0)+1);
            if(map.get(n) > nums.length/2) return  n;
        }

        return  -1;
    }
    public static void main(String[] args) {
        int n[]={1,2,3,1,1,2,2,2,1,1,2,2,2};
        System.out.println( majorityElement(n));
    }
}
