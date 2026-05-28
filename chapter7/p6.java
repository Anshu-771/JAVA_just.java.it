package chapter7;

import java.util.Scanner;

public class p6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double result = avg(a, b, c);
        System.out.println("the average is : " + result);
        sc.close();
    }

    static Double avg(int a, int b, int c) {
        return (double) (a + b + c) / 3;
    }

}
