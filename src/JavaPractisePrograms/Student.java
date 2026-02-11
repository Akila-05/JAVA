import java.util.LinkedList;
class Student
{
    String name;
    int age;

    Student(String na, int ag)
    {
        name = na;
        age = ag;
    }
    public String toString ()
    {
        return "Name : " + name + "  Age : " + age;
    }
    
    public static void main (String[]args)
    {
        LinkedList < Student > list1 = new LinkedList < Student > ();
        list1.add (new Student ("Haj", 20));
        list1.add (new Student ("Raj", 19));
        list1.add (new Student ("Sar", 18));
        list1.add (new Student ("Kan", 17));

        for (Student x:list1)
        {
         System.out.println (x);
        }
    }
}
