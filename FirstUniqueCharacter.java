import  java.util.*;
import java.util.stream.Collectors;

public class FirstUniqueCharacter {
    // java 7 solution
  public static char firstUniqueChar(String s){
     if(s == null || s.isEmpty()) throw  new IllegalArgumentException("string can't be null or empty");
      int freq[]= new int[256];
      for(char c:s.toCharArray()){ freq[c]++;}
      System.out.println(Arrays.toString(freq));
      for (char c: s.toCharArray()) {
          if( freq[c] == 1) return  c;
      }
      return  '\0';
  }
  // java 8 soltuion
  public static char firstUniqueCharUsingStream(String s){
     return s.chars().mapToObj(c->(char)c)
              .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))// LinkedHashmap used to presve order
              .entrySet().stream().filter(c->c.getValue()==1)
             .map(e->e.getKey())
             .findFirst()
             .orElse('\0');
            // .orElseThrow(NoSuchElementException::new);// if not found anything then throw exception if someone ask;
  }
    public static void main(String[] args) {
        System.out.println(firstUniqueChar("AabbCCs"));
        System.out.println("unqie char : "+ firstUniqueCharUsingStream("AAAsA")  +" ");
    }
}
