package chapter5;

import java.util.Scanner;

public class p4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
      
        for(int i = 10 ; i >= 1 ; i-- ){

            System.out.println(10+" X " +i+" = "+10*i);

        }
       
        sc.close(); 
    }
    
}
