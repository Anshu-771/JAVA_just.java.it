package chapter7;

import java.util.Scanner;

public class p4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Nunber : ");
        pattern_print(sc.nextInt());
        sc.close();

    }

    static void pattern_print(int n) {

        for (int i = n; i > 0; i--) {

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

}
