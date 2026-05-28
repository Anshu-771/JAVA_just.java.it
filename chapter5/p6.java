package chapter5;

import java.util.Scanner;

public class p6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
        int m,sum=0;
        for(int i = 1 ; i <= 10 ; i++ ){

            m = num*i;
            sum+=m;
            System.out.println(num+" X " +i+" = "+m);
            System.out.println("SUM is : "+sum);
        }
       
        sc.close(); 
    }
    
}
