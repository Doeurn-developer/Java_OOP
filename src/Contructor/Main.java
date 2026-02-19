package Contructor;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello all client");

//Contructor no parameter
        Car2 myCar = new Car2();
        System.out.println("Year :" + myCar.YearCar);
        System.out.println("Model :" + myCar.ModelCar);

//Contructor have parameter
        Car2 myCar1 = new Car2(1979, "Mar kleren");
        System.out.println("Year :" + myCar1.YearCar);
        System.out.println("Model :" + myCar1.ModelCar);

        System.out.println("Thank you for writing and checking");
    }
}



