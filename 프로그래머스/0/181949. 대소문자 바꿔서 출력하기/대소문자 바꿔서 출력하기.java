import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String answer = "";
        
        
        for (int i = 0; i < a.length(); i++)
        {  
            char gg = a.charAt(i);
            
           if (Character.isUpperCase(gg))
           {
               answer += Character.toLowerCase(gg);
           }
            else
            {
                answer += Character.toUpperCase(gg);
            }  
        }
        System.out.println(answer);
    }
}