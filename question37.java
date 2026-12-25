// Write a program to reverse a number n.

import java.util.*;
public class question37 {
    public static void main(String[] args){

       Scanner sc = new Scanner(System.in);

       System.out.println("Enter n: ");
       int n = sc.nextInt();

       int rev = 0;

       while(n>0){
        int digit = n%10;
        rev = rev*10 + digit;
       n = n/10;

       }
       System.out.println(rev);
    }
}
