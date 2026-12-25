// Write a program to find the smallest digit in a number n.

import java.util.*;
public class question39 {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();


        int smallest = 9;

        while(n>0){
            int digit = n%10;

            if(digit<smallest){
                smallest = digit;
            }
            n = n/10;
        }
        System.out.println(smallest);
    }
}
