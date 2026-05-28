public class test1 {
    public static void main(String[] args) {
        Integer a = 10;
        Integer b = 20;
        System.out.println("Before");
        System.out.println("a --> "+a);
        System.out.println("b --> "+b);
        swap(a, b);
        System.out.println("After");
        System.out.println("a --> "+a);
        System.out.println("b --> "+b);
    }

    static public void swap(Integer x, Integer y){
        System.out.println("Before");
        System.out.println("x --> "+x);
        System.out.println("y --> "+y);
        Integer z = x;
        x = y;
        y = z;
        System.out.println("After");
        System.out.println("x --> "+x);
        System.out.println("y --> "+y);
    }
}
