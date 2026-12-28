// Write a program to replace all zeros in a number n with the digit 5.

import java.util.Scanner;

public class question42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n: ");
        int n = sc.nextInt();

        int result = 0;
        int place = 1;

        if (n == 0) {
            result = 5;
        } else {
            while (n > 0) {
                int digit = n % 10;

                if (digit == 0) {
                    digit = 5;
                }

                result = result + (digit * place);
                place = place * 10;
                n /= 10;
            }
        }

        System.out.println(result);
        sc.close();
    }
}






