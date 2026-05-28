package chapter7;

import java.util.Scanner;

public class p2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Nunber : ");
        pattern_print(sc.nextInt());
        sc.close();

    }

    static void pattern_print(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

}
