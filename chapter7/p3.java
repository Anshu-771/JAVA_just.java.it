package chapter7;

import java.util.Scanner;

public class p3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number till which you want a sum : ");

        int result = sum(sc.nextInt());
        System.out.println("The sum is : " + result);
        sc.close();

    }

    static int sum(int n) {

        if (n == 0) {
            return 0;
        } else {
            return n + sum(n - 1);
        }
    }

}
