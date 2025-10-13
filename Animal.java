import java.util.Scanner;

class Animal {
    public static void main(String args[]){
    void eat() {
        System.out.println("Eating");
    }
}
}
class Dog extends Animal{
    void bark(){
        System.out.println("Barking");
    }
}
class inheritance{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}
