package Polymorphism;

public class Animal {
    // this three public is method overloading
    public void getInfo(){
        System.out.println("This is general information..... ");
    }
    public void getInfo(String name){
        System.out.println("This is animal name : " +name);
    }
    public void getInfo(int leg){
     System.out.println("This is animal leg : " +leg);
    }
}
