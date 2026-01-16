import java.util.*;

/**
 * isAnagram
 */
public class IsAnagram {
    public static <T> boolean isGenericAnagram(T[] a, T[] b){
        if( a == null || b == null || a.length == 0 || b.length == 0) return false;
        Map<T ,Integer> map = new HashMap<>();
        for(T x :a) map.put(x,map.getOrDefault(x,0)+1);
        for (T x :b){
            Integer count = map.get(x);
            if (count == null || count == 0) return false;
            map.put(x, count - 1);
        }
        return true;
    }
    public static  boolean isAnagram(String s,String t){
        if(s.length() != t.length()) return  false;
       int []count = new int[256];
       for(char c : s.toCharArray() ) count[c]++;
       for(char c : t.toCharArray()) {
           if( --count[c] < 0 ) return  false;
       }
       return  true;
    }

    public static void main(String[] args) {

        System.out.println("isAnagram : " + isAnagram("abc","bac"));
        System.out.println("isAnagram : " + isAnagram("-121_","-11_3"));
        System.out.println("isAnagram : " + isAnagram("a1dd","ad1d"));
        System.out.println("isAnagram : " + isGenericAnagram("abc".split("") ,"bac".split("") ));
    }
}
