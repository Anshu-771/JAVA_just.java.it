public class Try {
    public static void main(String[] args) {
        C s = new C();
        s.fun();
    }
}

// interface phone {
// int a = 10;
// }

// class samsung implements phone {

// }

class A {
    void fun() {
        System.out.println("A");
    }
}

class B {
    void fun() {
        System.out.println("B");
    }
}

class C extends A ,B{
    // void fun() {
    // System.out.println("C");
    // }
}
