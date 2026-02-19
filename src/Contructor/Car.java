//Not Parameter
package Contructor;
public class Car {
   int modelYear;
   String modelName;

   public Car() {
       modelYear = 1998;
       modelName = "ToyoTa";
   }
    public static void main (String[] args) {

        Car myCar = new Car();
        System.out.println(myCar.modelYear+"  "+myCar.modelName);
    }
}
