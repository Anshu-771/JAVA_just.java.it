package chapter7;

import java.util.Arrays;
import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);

        System.out.println("Enter the number if you want the table of it :  ");
        int n = sr.nextInt();

        table1(n);
        int[] sarr = table(n);
        System.out.println(Arrays.toString(sarr));

        sr.close();

    }

    static void table1(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " X " + i + " = " + n * i);
        }
    }

    static int[] table(int n) {
        int[] arr = new int[10];
        for (int i = 1; i <= 10; i++) {
            arr[i - 1] = n * i;
            // System.out.println(n + " X " + i + " = " + n * i);

        }
        return arr;
    }
}
