import  java.util.*;

/**
 * A number is happy if:
 * 19 → 1² + 9² = 82
 * Replace the number by the sum of squares of its digits
 * 82 → 8² + 2² = 68
 * Repeat the process
 * 68 → 6² + 8² = 100
 * 100 → 1² + 0² + 0² = 1 ✅
 * If it becomes 1 → Happy
 *20 → 2² + 0² = 4
 * 4  → 4² = 16
 * 16 → 1² + 6² = 37
 * 37 → 3² + 7² = 58
 * 58 → 5² + 8² = 89
 * 89 → 8² + 9² = 145
 * 145 → 1² + 4² + 5² = 42
 * 42 → 4² + 2² = 20  🔁 (cycle)
 * If it loops forever → Not Happy
 */
public class HappyNumber {
    public static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)){
            seen.add(n);
            n = getNext(n);
        }
        return n == 1;
    }
    public static int getNext(int n){
        int sum =0 ;
        while (n >0){
            int digit = n%10;
            sum += digit * digit;
            n /=10;
        }
        System.out.println(sum);
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(isHappy(19)); // true
        System.out.println(isHappy(2));  // false
    }
}
