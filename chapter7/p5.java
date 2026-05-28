package chapter7;

import java.util.Scanner;

public class p5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Nunber : ");
        fibo(sc.nextInt());
        sc.close();

    }

    static void fibo(int n) {

        int i = 0;
        int j = 1;
        int fib;
        for (int k = 0; k < n; k++) {

            if (k == 0 || k == 1) {
                System.out.println(k);
            } else {
                fib = j + i;
                i = j;
                j = fib;
                System.out.println(fib);
            }

        }

    }

}
