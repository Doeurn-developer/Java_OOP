package Contructor;

import java.lang.reflect.Member;

public class Car2 {
    int YearCar;
    String ModelCar;


//Contructor no parameter
    public Car2(){
        YearCar = 1902;
        ModelCar = "Lamborkini";
    }

//Contructor have parameter
    public Car2(int Year,String Model) {
      YearCar = Year;
      ModelCar = Model;
    }
}
