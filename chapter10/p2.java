package chapter10;

class A {
    A() {
        System.out.println("CLASS A");
    }
}

class B extends A {
    B() {
        System.out.println("CLASS B");
    }
}

class C extends B {
    C() {
        System.out.println("CLASS C");
    }
}

public class p2 {
    public static void main(String[] args) {
        C c = new C();
    }
}
