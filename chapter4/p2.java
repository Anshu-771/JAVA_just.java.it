package chapter4;

public class p2 {

    public static void main(String[] args) {
        int m1=98,m2=78,m3=56;

        double percentage = (double)((m1+m2+m3)*(100))/300;

        if(percentage >= 40 && m3 >= 33 && m1 >= 33 && m2 >= 33 )
        {
            System.out.println("PASS");
        }
        else
        {
            System.out.println("FAIL");
        }  
    }
    

}
