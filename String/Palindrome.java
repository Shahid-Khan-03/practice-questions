package String;

import java.util.Scanner;

// java programme to check given String is palindrome or not
public class Palindrome {
    
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        String rev="";
        
        for(int i=(s1.length()-1);i>=0;i--){
            rev = rev + s1.charAt(i);
        }
        
        if (s1.equalsIgnoreCase(rev)) {
            System.out.println("The given String is Palindrome ");
        }else{
             System.out.println("The given String is not Palindrome ");
        }
        
        sc.close();
    }
}
