// Write a program to display all the digits of a number n (one per line).

import java.util.Scanner;
public class question34 {
    public static void main(String[]args){


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        for(int i=1; n>0; i++){
            int digit = n%10;

            n = n/10;
        
        System.out.println(digit);
        }
    }
}
