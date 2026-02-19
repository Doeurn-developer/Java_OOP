package DemoEmployyee;

public class Employee {
//field /varible
    private int id;
    private String lastname;
    private String firstname;
    private int salary;

//Constructor
    public Employee(int id, String lastname, String firstname, int salary) {
        this.id = id;
        this.lastname = lastname;
        this.firstname = firstname;
        this.salary = salary;
    }

    public int getId() {
        return this.id;
    }
    public String getLastname() {
        return this.lastname;
    }
    public String getFirstname() {
        return this.firstname;
    }
    public String getFullname() {
        return this.lastname + " " + this.firstname;
    }
    public int getSalary() {
        return this.salary;
    }
    public void setSalary(int salary){
        this.salary = salary;
    }
    public int getAnnualSalary(){
        return this.salary*12;
    }
    public  int raiseSalary(int percent){
        return (salary*percent) /100 +salary;   //(100*10)/100 + 100 =110
    }
    public String toString(){
        return "Employee [id = " +this.id + ",name = " +getFullname() + ",salary =" +this.salary + "] ";
    }

}
