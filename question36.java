// Write a program to find the product of all digits of a number n.

import java.util.*;

public class question36 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int product = 1;

        while (n > 0) {
            int digit = n % 10;
            product = product * digit;
            n = n / 10;
        }
        System.out.println(product);
    }
}
