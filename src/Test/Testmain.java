package Test;

public class Testmain {
    public static void main(String[] args) {
        System.out.println("Hello World");

        //To create Object from user
       User user =new User();
       user.Register("dara","dara@gmail.com ","Dara123 ","Student");
       user.getInfo();
    }
}
