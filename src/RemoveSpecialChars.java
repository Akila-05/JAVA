import java.util.*;
public class RemoveSpecialChars
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder();
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isLetterOrDigit(ch) || Character.isWhitespace(ch)){
                res.append(ch);
            }

        }
        System.err.println(res.toString());
    }
}
