package chapter2;

public class p2 {
    
    public static void main(String[] args) {
        
        char grade = 'A';

        grade = (char)(grade + 8);
        System.out.println("the grade is (Encryption) : "+grade);
        grade = (char)(grade - 8);
        System.out.println("the grade is (Decryption) : "+grade);


    }

}
