import java.util.*;

/**
 * 6. Top K Frequent Elements in array
 * Logic: frequency + min heap
 * nums → freq map → min heap (size k) → result
 * add (1,3) → [(1,3)]
 * add (2,2) → [(2,2),(1,3)]
 * add (3,1) → remove (3,1)
 * final heap → (2,2),(1,3)
 *Time: O(n log k)
 * Space: O(n + k)
 * Q1: Why min-heap not max-heap? * Because we only keep top K. Removing smallest is cheaper.
 * * Q2: Can we do better than O(n log k)?*  * Yes: Bucket Sort approach → O(n) But heap is more practical.
 * * Q3: What if frequencies are equal? Order doesn’t matter unless specified.
 */
public class TopKElementArray {
    public static int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
        Map<Integer,Integer> freq = new HashMap<>();
        for(int n:nums) freq.put(n, freq.getOrDefault(n,0)+1);
        //fix for null NPE
        k = Math.min(k,freq.size());
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[1],b[1]));// imp Min-Heap of size K [value, frequency]
        for(Integer key: freq.keySet()){
            pq.add(new int[]{key,freq.get(key)});
            if(pq.size() > k) pq.poll();// Keep only top K elements
        }
        int [] res = new int[k];
        for (int i = k-1; i >= 0 ; i--) res[i] = pq.poll()[0]; // Reverse fill because heap gives smallest first.
        return res;// no solution found
    }
    public static void main(String[] args) {
        int arr[] ={1,1,2,2,2,4,4,4,4,4};
        System.out.println(Arrays.toString(topKFrequent(arr,5)));
    }}
