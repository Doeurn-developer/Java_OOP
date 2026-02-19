package Super_keyword;

public class ExecMain {
    public static void main(String[] args) {
//Create Object Vehicle
       Vehicle vehicle = new Vehicle();
       vehicle.display();
       System.out.println("vehicle is speed " +vehicle.speed);
       System.out.print("=========================\n\n \n");

//Create Object car
        Car car = new Car();
        car.show();
//        System.out.println("car is speed " +car.speed);   //parent

    }
}
