import java.util.*;
class Fruits
{
    String name;
    Fruits (String na)
    {
        name = na;
    }

    String getData ()
    {
        return "Name : " + name;
    }


    public static void main (String args[])
    {
        // create a vector with initial capacity = 2
        Vector < Fruits > fruits_vec = new Vector < Fruits > (2);

        //add elements to the vector
        fruits_vec.add (new Fruits ("Grapes"));
        fruits_vec.add (new Fruits ("Melon"));
        fruits_vec.add (new Fruits ("Kiwi"));
        fruits_vec.add (new Fruits ("Apple"));
    
        //print current size and capacity of the vector
        System.out.println ("Vector Size: " + fruits_vec.size ());
        System.out.println ("Default Vector capacity increment: " + fruits_vec.capacity ());
    
        //add more elements to the vector
        fruits_vec.add (new Fruits ("Orange"));
        fruits_vec.add (new Fruits ("Mango"));
        fruits_vec.add (new Fruits ("Fig"));

        //print current size and capacity again
        System.out.println ("Vector Size after addition: " + fruits_vec.size ());
        System.out.println ("Vector Capacity after increment: " + fruits_vec.capacity ());
    }
}
