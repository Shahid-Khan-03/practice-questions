package String;

import java.util.Scanner;


// Java program to convert the given string into lower case without using toLowerCase method.
public class TolowerCase {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        String s2="";
        
        for(int i=0;i<s1.length();i++){
            int ch=s1.charAt(i);
            if (ch>=65 && ch<=90) {
                ch=ch+32;
            }
            s2=s2+ (char) ch;
        }

        System.out.println("Output : "+s2);
        sc.close();
    }
}