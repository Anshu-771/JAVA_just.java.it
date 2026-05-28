package chapter3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p1 {


    public static void main(String[] args) throws IOException {
        

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String sr = new String();
        System.out.println("Enter the String : ");
        sr = br.readLine();

        System.out.println("the String in LOWER_CASE : "+ sr.toLowerCase());

    }

    
}
