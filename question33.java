// Write a program to count the number of digits in a number n.

import java.util.Scanner;
public class question33 {
   public static void main(String[] args){
 
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter n: ");
    int n = sc.nextInt();

    int count = 0;
    for(int i =1; n>0; i++){

       n = n/10;
    
    count++;
    }
    System.out.println(count);

   } 
}

