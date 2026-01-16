import java.util.*;
/*
    // generic method work for integer, string character, even custom class  must override proper equal and hashcode
    duplicate element : 1  true //  Integer []a ={1,21,10,1};
    duplicate element : Person{id=1}  true // Person[] personList = { new Person(1),new Person(1),new Person(3),new Person(4) };
 */
public class IsDuplicate {
    // generic method work for integer, string character, even custom class  must override proper equal and hashcode
    public static <T> boolean containsDuplicate(T[] arr){
        if (arr == null || arr.length == 0) return false;
        Set<T> set = new HashSet<>();
        for(T n : arr){
            if(!set.add(n)){ System.out.println("duplicate element : "+n);  //print duplicate element
                 return true;}
        }return false;
    }
    public static void main(String[] args) {
        Integer []a ={1,21,10,1};
        System.out.println(containsDuplicate( a));
           Person[] personList = { new Person(1),new Person(1),new Person(3),new Person(4) };
           System.out.println(containsDuplicate( personList ));
    }
}
class Person {
    int id;
    Person(int id) { this.id = id; }
    @Override public boolean equals(Object o) {
        return o instanceof Person p && id == p.id;
    }
    @Override public int hashCode() {
        return id;
    }
    @Override public String toString() {
        return "Person{id=" + id + "}";
    }
}