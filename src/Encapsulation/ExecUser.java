package Encapsulation;

public class ExecUser {
    public static void main(String[] args) {


        //create object ser
        User user = new User();
        user.setId(1);
        user.setUsername("Padon");
        user.setEmail("padon@gmail.com");
        user.setPassword("Padon1202");


        //method get from user

       System.out.println("My id :"+user.getId());
       System.out.println("My name :" +user.getUsername());
       System.out.println("My email :" +user.getEmail());
       System.out.println("My password : " +user.getPassword());


    }
}
