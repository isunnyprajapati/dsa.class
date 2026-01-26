package queses;

// abstraction
abstract class Animal {
    Animal(){
        System.out.println("hii");
    }
    Animal(int k){
        System.out.println(k);
    }
    int j = 100;
    abstract void makeSound();
    void eat() {
        System.out.println("eatingAnimal");
    }
}
class Dog extends Animal {
     int k = 10;
    void makeSound(){
        System.out.println("Animal sound");
    }
    @Override void eat() {
        System.out.println("eatingDog");
    }
}
class Cat extends Dog{
    void meow(){
        System.out.println("meow");
    }
}
// interface
interface Inter {
    int k = 0;
    void shout();
    void doSomething();
}
class Trial implements Inter {
    public void shout(){
        System.out.println("shout");
    }
    public void doSomething(){
        System.out.println("doSomething");
    }
}
interface Ext extends Inter {
    void exten();
}
class ExtTrial implements Ext {
    public void shout(){
        System.out.println("extShout");
    }
    public void doSomething(){
        System.out.println("extDoSomething");
    }
    public void exten(){
        System.out.println("extendedVersion");
    }
}

// a test of multiple implementation
interface A {
    void a();
}
interface B {
    void a();
}
class C implements A, B {
    public void a(){
        System.out.println("a");
    }
}
public class TestRun2 {

    public static void main(String[] args) {
        Trial tr = new Trial();
        tr.doSomething();
        tr.shout();
        ExtTrial extr = new ExtTrial();
        extr.doSomething();
        extr.shout();
        extr.exten();
    }
}


