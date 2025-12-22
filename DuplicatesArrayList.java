import java.util.*;
public class DuplicatesArrayList {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>();
        al.add(20);
        al.add(80);
        al.add(100);
        al.add(20);
        al.add(100);
        al.add(50);
        System.err.println("Originial Array List: "+al);
        HashSet<Integer> s = new HashSet<>();
        HashSet<Integer> d = new HashSet<>();
        for(Integer i: al){
            if(!s.add(i)){
                d.add(i);
            }
        }
        System.err.println("Duplicate elements:"+d);
    }
}
