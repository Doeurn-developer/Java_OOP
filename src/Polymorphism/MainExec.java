package Polymorphism;

public class MainExec {
    public static void main(String[] args) {
// poly (many) + morphism (form) ==> many form
//    Ex : Animal ,people
//       Polymorphism have 2 type  ==> Static(method overloading )=> when to compile And dynamic (override method )=> when to run time
//        -static polymorphism ==> method overloading

        Animal animal = new Animal();
        animal.getInfo();
        animal.getInfo("Popey");
        animal.getInfo(12);
        System.out.println("=====================\n\n");
//       -dynamic polymorphism ==> override method
        Animal dog = new Dog();
        dog.getInfo();
        dog.getInfo(5);
        dog.getInfo("KI kI");

        System.out.println("======================\n\n");
        Animal fish = new Fish();
        fish.getInfo();
        fish.getInfo(5);
        fish.getInfo("Funny");
    }
}
