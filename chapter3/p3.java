package chapter3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p3 {


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Your Name : ");
        String sr = br.readLine();


        System.out.println(String.format("Dear %s, thanks A Lot!!", sr));


        
    }
    
}
