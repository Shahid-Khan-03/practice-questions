package String;

import java.util.Scanner;
// java programme to convert String into Character Array without using method
public class ToCharacterArr {
    
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        char[] arr=new char[s1.length()];
        
        for(int i=0;i<s1.length();i++){
            arr[i]=s1.charAt(i);
        }
         System.out.print("The Character Array is : ");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+",");
        }

        sc.close();
    }
}
