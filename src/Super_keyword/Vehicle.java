package Super_keyword;

public class Vehicle {

//data member /field / variable

    int speed = 120;

//constructor
    public Vehicle() {
        System.out.println("This is a Vehicle constructor");
    }
    public Vehicle(String name ){
        System.out.println("The name of the vehicle is"+name);
    }

//method
public void display() {
    System.out.println("This is a Vehicle display");
}
}
