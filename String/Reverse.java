package String;

import java.util.Scanner;

// java programme to reverse the given String
public class Reverse {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        String rev="";
        
        for(int i=(s1.length()-1);i>=0;i--){
            rev = rev + s1.charAt(i);
        }

        System.out.println("Reverse String is : "+rev);
        sc.close();
    }
}
