class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class MethodOverriding{
    public static void main(String[] args){
        Animal a=new Animal();
        a.sound();

        Animal d=new Dog();
        d.sound();

        Animal c=new Cat();
        c.sound();
    }
}