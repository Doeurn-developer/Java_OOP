package Contructor;
// Use Parameter
public class Car1 {
    int modelYear;
    String modelName;


    public Car1(int Year, String Name) {
        modelYear = Year;
        modelName = Name;
    }
    public static void main (String[] args) {
        Car1 myCar = new Car1(1996,"Muatang");
        Car1 myCar1 = new Car1(1996,"BMW");
        System.out.println(myCar.modelYear+" "+myCar.modelName);
        System.out.println(myCar1.modelYear+" "+myCar1.modelName);
    }
}