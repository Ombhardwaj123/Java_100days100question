// 38. Write a program to find the largest digit in a number n.
import java.util.*;
public class question38 {
    public static void main(String[] args){

        

        Scanner sc = new Scanner(System.in);
       System.out.println("Enter the no.: ");

       int n = sc.nextInt();

        int largest = 0;

       while(n>0){
        int digit = n%10;

        if(digit > largest){
        largest = digit;
        }
        n = n/10;
       }
System.out.println(largest);
    }
}


