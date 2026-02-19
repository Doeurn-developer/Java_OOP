package Encapsulation;

public class User {
//id,username,email,password =>private
//method get() ,set() =>public

     private int id;
     private String username;
     private String email;
     private String password;

//set()=> void with param
     public void setId(int id){
         this.id=id;
     }
     public void setUsername(String username){
         this.username=username;
     }
     public void setEmail(String email){
         this.email=email;
     }
     public void setPassword(String password){
         this.password=password;
     }
//get => return type on param
     public int getId(){
         return this.id;
     }
     public String getUsername(){
         return this.username;
     }
     public String getEmail(){
         return this.email;
     }
     public String getPassword(){
         return this.password;
     }



}
