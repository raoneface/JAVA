//package java8.Day1;

// defender method // default method // virtual Extension Methods
interface Animal {
    void eating();

    void sleeping();

    default void running() {
        System.out.println("Animal running");
    }
    default void thinking(){
        System.out.println("animal can think");
    }
}
class Dog implements Animal {
    public void eating() {
        System.out.println("Dog is eating");
    }
    public void sleeping() {
        System.out.println("Dog is sleeping");
    }
}
class Cat implements Animal {
    public void eating() {
        System.out.println("cat is eating");
    }
    public void sleeping() {
        System.out.println("cat is sleeping");
    }
    public void running(){
        System.out.println("cat is running");
    }
    public void thinking(){
        System.out.println("Cat is thinking");
    }
}
public class Demo1 {
    public static void main(String[] args) {
        Animal ani = new Dog();
        // ani.sleeping();
        // ani.eating();
        // ani.running();
        // ani.thinking(); 
        ani = new Cat();
        ani.eating();
        ani.sleeping();
        ani.thinking();
        ani.running();
    }
}
