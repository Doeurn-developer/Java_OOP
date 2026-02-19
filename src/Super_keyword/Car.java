package Super_keyword;

public class Car extends Vehicle {

//    constructor
    public Car() {
        super("Toyota");
        System.out.println("This is a Car for my gf ");
    }
// method
    public void show(){
        super.display();
        System.out.println("This is a Car constructor .the speed of the car is 180" +super.speed);
    }



}
