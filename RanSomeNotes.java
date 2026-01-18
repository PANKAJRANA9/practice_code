import java.util.*;

/**
 * using two string ransom , strin magzine can we make new string.
 */
public class RanSomeNotes {
    public static boolean canConstruct(String ransom, String magazine) {
        if(ransom.length() > magazine.length()) return false;
        int[] count = new int[256];
        for(char c: magazine.toCharArray()){ count[c]++; }
        for (char c :ransom.toCharArray() ) {
            if( --count[c] < 0) return  false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("isRamsom possible : " + canConstruct("Pankaj Rana" ,"Rana kumar Pankaj ram shyam"));
    }
}
