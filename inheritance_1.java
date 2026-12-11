class Parent{

}
class Child extends Parent{

}

//example of inheritance
class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}
class Puppy extends Dog{
    void pup(){
        System.out.println("Puppy pups!");
    }
}

class Cat extends Animal{
    void mew(){

    }
}
public class inheritance_1 {
    public static void main(String[] args){
        Puppy p = new Puppy();

        //multilevel inheritance
        p.eat();
        p.bark();
        p.pup();

        //hierarchical - own and parent method access
        Cat c = new Cat();
        c.eat();
        c.mew();
    }
}
