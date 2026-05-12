package String;

import java.util.Scanner;

// java programme to convert String into Character Array using method
public class ToCharacterArrByMethod {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        String s1=sc.nextLine();
        char[] arr=s1.toCharArray();
        
       System.out.print("The Character Array is : ");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+",");
        }
        
        sc.close();
    }
}
