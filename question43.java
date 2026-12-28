// Write a program to find the sum of the first and last digit of a number n.

import java.util.*;

public class question43 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int lastDigit = n % 10;

        int firstDigit = -1;

        while (n > 0) {
            firstDigit = n % 10;
            n /= 10;
        }

        System.out.println("sum = " + (firstDigit + lastDigit));

    }
}
