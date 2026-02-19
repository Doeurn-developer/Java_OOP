package Test;

public  class Main {
    public static void main(String[] args){
        System.out.println("hello wold");


System.out.println("\n-----------------------\n");
//    to creat object from class dog
        Dog dog1 = new Dog();
        dog1.Bark();
        dog1.Eat();
        dog1.Sleep();

        System.out.println("name:" + dog1.name);
        System.out.println("age :" +dog1.age);
        System.out.println("color:" + dog1.color);

        System.out.println("\n-----------------\n");
    }

}