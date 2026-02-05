import java.util.*;
public class HashSetDemo
{
    public static void main (String[]args)
    {
        HashSet < Integer > hs = new HashSet < Integer > ();
        hs.add (17);
        hs.add (13);
        hs.add (27);
        hs.add (12);
        hs.add (45);
        System.out.println (hs);
        System.out.println (hs.size ());
        for (int e:hs)
        {
            System.out.println (e);
        }
        Iterator it = hs.iterator ();
        while (it.hasNext ())
        {
            System.out.println (it.next ());
        }
    }
}
