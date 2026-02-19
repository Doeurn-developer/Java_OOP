package DemoEmployyee;

public class MainExecute {
    public static void main(String[] args) {
//Create Object Employee
        Employee emp = new Employee( 1,"Dara" ,"Sloy",200);

        System.out.println(emp.toString());
        System.out.println("ID :" +emp.getId());
        System.out.println("LastName :" +emp.getLastname());
        System.out.println("FirstName :" +emp.getFirstname());
        System.out.println("Fullname :" +emp.getFullname());
        System.out.println("Salary :" +emp.getSalary());
        System.out.println("Annual Salary :" +emp.getAnnualSalary());
        System.out.println("Raise Salary :" +emp.raiseSalary(20));

        System.out.println("---------------------------------------------");

        Employee emp2 = new Employee( 2,"Tbol" ,"Vorn",5000);

        System.out.println(emp2.toString());
        System.out.println("ID :" +emp2.getId());
        System.out.println("LastName :" +emp2.getLastname());
        System.out.println("FirstName :" +emp2.getFirstname());
        System.out.println("FullName :" +emp2.getFullname());
        System.out.println("Salary :" +emp2.getSalary());
        System.out.println("Annual Salary :" +emp2.getAnnualSalary());
        System.out.println("Raise Salary :" +emp2.raiseSalary(10));


        System.out.println("----------------------------------/n");

        Employee emp3 = new Employee( 3,"Chorm" ,"Chandoeurn",1000);

        System.out.println(emp3.toString());
        System.out.println("ID :" +emp3.getId());
        System.out.println("LastName :" +emp3.getLastname());
        System.out.println("FirstName :" +emp3.getFirstname());
        System.out.println("FullName :" +emp3.getFullname());
        System.out.println("Salary :" +emp3.getSalary());
        System.out.println("Annual Salary :" +emp3.getAnnualSalary());
        System.out.println("Raise Salary :" +emp3.raiseSalary(10));
    }
}
