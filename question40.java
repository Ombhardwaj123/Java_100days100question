// 40. Write a program to count the number of even digits and odd digits in a number n.

import java.util.*;

public class question40 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        int evenCount = 0;
        int oddCount = 0;
        if (n == 0) {
            evenCount = 1;
        } else {
            while (n > 0) {
                int digit = n % 10;

                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                n = n / 10;
            }
        }
        System.out.println("Even digits: " + evenCount);
        System.out.println("Odd digits: " + oddCount);
    }

}
