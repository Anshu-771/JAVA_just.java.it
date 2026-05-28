package chapter4;

import java.util.Scanner;

public class p3 {
    public static void main(String[] args) {
        
        Double Tax;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Salary : ");
        int sal = sc.nextInt();

        if(sal>1000000)
        {
            Tax = (double)sal*30/100;
        }
        else if(sal<=1000000 && sal>500000)
        {
            Tax = (double)sal*20/100;
        }
        else if(sal<=500000 && sal>250000)
        {
            Tax = (double)sal*5/100;
        }
        else
        {
            Tax = 0.0;
            System.out.println("Tax is not applicable salary is less than 2.5L ");
        }

        System.out.println("Salary : "+ sal);
        System.out.println("Tax : "+ Tax);
        sc.close();

    }
}
