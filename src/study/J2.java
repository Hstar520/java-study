package study;

public class J2 {
    public static void main(String[] args) {
        Cat cat1 = new Cat();
        cat1.shout();

        Animal cat2 = new Cat();
        cat2.shout();
    }
}

class Animal {
    public void shout() {
        System.out.println("动物发出的声音");
    }
}

class Cat extends Animal {
    @Override
    public void shout() {
        System.out.println("喵");
    }
}
