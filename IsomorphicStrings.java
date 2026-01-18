import  java.util.*;
/*
. Isomorphic Strings
Logic: consistent mapping


 */
public class IsomorphicStrings {
    public static boolean isIsomorphic(String s, String t) {
        if(s.length() !=t.length()) return false;
        Map<Character,Character> map = new HashMap<>();
        Set<Character> charUsedSet = new HashSet<>();
        for (int i = 0; i <s.length() ; i++) {
            char a = s.charAt(i); char b = t.charAt(i);
            if(map.containsKey(a)){
              if(  map.get(a) !=b ) return  false;
            }else {
              if( charUsedSet.contains(b)) return false;
                  map.put(a,b);
              charUsedSet.add(b);
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println("egg and odd are ismorphic : "+isIsomorphic("egg","odd"));
        System.out.println("foo and boo are not ismorphic : "+isIsomorphic("foo","bar"));

    }
}
