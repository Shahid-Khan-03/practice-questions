package String;

import java.util.Scanner;

//java programme to remove digit from the string
public class RemoveDigit {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        String s2="";
        
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(ch>=65 && ch<=90 || ch>=97 && ch<=122){
                s2=s2+ch;
            }
        }

        System.out.println("The STring without digit : "+s2);
        sc.close();
    }
}
