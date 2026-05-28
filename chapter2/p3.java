package chapter2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p3 {


    public static void main(String[] args) throws IOException{
    
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter The Number : ");
        int num = Integer.parseInt(br.readLine());

        if(num >= 30)
            System.out.println("user win");
        else
            System.out.println("user lose");

    }
    
}
