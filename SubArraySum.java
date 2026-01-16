import java.util.*;

public class SubArraySum {
    public static int subarraySum(int[] nums, int k) {
        int count=0 , sum =0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for( int n : nums){
            sum += n;
           count +=  map.getOrDefault(sum -k,0 );
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        //System.out.println(map);
     return count;
    }
    public static void main(String[] args) {
        int nums[]={1,2,3,4,5};
        System.out.println(subarraySum(nums, 9));
    }
}
