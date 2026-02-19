package Test;

public class User {
    //state =>Username ,Email ,role ,password
    public String Username;  // use public
    private String Email;    // use private
    protected String Role;   // use protected
    String Password;         // use default
    //Behavior=> register and get into

    public void Register (String name ,String email ,String password ,String role){
        Username = name;
        Email = email;
        Role =role;
        Password =password;
    }
    public void getInfo(){
        System.out.println("Name : " +Username);
        System.out.println("Email :" +Email);
        System.out.println("Role :"+Role);
        System.out.println("Password :"+Password);
    }
}
