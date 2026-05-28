package chapter5;

import java.util.Scanner;

public class p3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
      
        for(int i = 1 ; i <= 10 ; i++ ){

            System.out.println(num+" X " +i+" = "+num*i);

        }
       
        sc.close(); 
    }
    
}
