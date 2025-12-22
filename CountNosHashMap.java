import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class CountNosHashMap {
    public static void main(String[] args)
    {
        int a[] ={1,8,2,8,10,3,2,10,1,3};
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=0; i<a.length; i++){
            al.add(a[i]);
        }
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0; i<al.size(); i++){
            hm.putIfAbsent(al.get(i), Collections.frequency(al,al.get(i)));
        }
        System.err.println(hm);
    }
    
}
