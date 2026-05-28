package chapter11;

public class p2 {
    public static void main(String[] args) {
        Human h = new Human();
        h.eat();
        h.sleep();
        h.bite();
        h.jump();
    }
}

interface BasicAnimal {
    void eat();

    void sleep();
}

class Monkey {
    void bite() {
        System.out.println("biting");
    }

    void jump() {
        System.out.println("jumping");
    }
}

class Human extends Monkey implements BasicAnimal {
    @Override
    public void eat() {
        System.out.println("eating");
    }

    @Override
    public void sleep() {
        System.out.println("sleeping");
    }
}
