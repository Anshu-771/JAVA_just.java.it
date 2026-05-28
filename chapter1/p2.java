package chapter1;

public class p2 {

    public static void main(String[] args) {
        
        int m1,m2,m3;
        m1 = 89;
        m2 = 78;
        m3 = 90;

        int total = m1+m2+m3;
        double percentage = (total/300.00)*100.00;
        System.out.println("the percentage is : " + percentage);
        System.out.println("the CGPA is : "+ (percentage/10));

    }
    
}
