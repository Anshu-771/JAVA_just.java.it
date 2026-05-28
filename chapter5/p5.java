package chapter5;

import java.util.Scanner;

public class p5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
        int fac = num;
        for(int i = num ; i>0 ; i-- ){
            
            if (i-1 == 0) 
            {
                fac*=1;
            }
            else
            {
                fac*=i-1;
            }

        }
        System.out.println("factorial is : "+fac);
       
        sc.close(); 
    }
    
}
