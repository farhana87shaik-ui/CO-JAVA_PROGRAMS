class Animal{
    void speak(){
        System.out.println("animal sounds");
    }
}
class Dog extends Animal{
    void speak(){
        System.out.println("dog will bark");
    }
}
class cat extends Animal{
    void speak(){
        System.out.println("cat sounds as meaww");
    }
}
public class polymorphism{

public static void main(String[]args){
    //method overriding
    //it is runtime execution in polymorphism
    Animal a1=new Dog();
    a1.speak();
    Animal b2=new cat();
    b2.speak();

}
}