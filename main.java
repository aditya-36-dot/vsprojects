import java.util.ArrayList;



abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {

        this.name = name;
        this.id = id;

    }

    public String getname() {
        return name;
    }

    public int getid() {
        return id;
    }

    public abstract double calculatesalary();

    @Override

    public String toString() {
        return "Employee[Name = " + name + " , id =" + id + "salary = " + calculatesalary() + "]";
    }

}




class fulltimeemployee extends Employee {

    private double monthlysalary;

    public fulltimeemployee(int id, String name, double salary) {
        super(name, id);

        this.monthlysalary = salary;

    }

    @Override
    public double calculatesalary() {
        // TODO Auto-generated method stub
        return monthlysalary;
    }

}





class parttimeemployee extends Employee {
    private int hoursworked;
    private double hoursrate;

    public parttimeemployee(String name, int id, int hoursworked, double hoursrate) {
        super(name, id);

        this.hoursworked = hoursworked;
        this.hoursrate = hoursrate;

    }

    @Override
    public double calculatesalary() {
        // TODO Auto-generated method stub
        ;
        return hoursworked * hoursrate;
    }
}



class payrollsystem{

    // ArrayList<Employee> employeelist = new ArrayList<>();

    private ArrayList<Employee> employeelist;

    public payrollsystem(){

        employeelist = new ArrayList<>();
    }

    public void addEmployee (Employee employee){
         employeelist.add(employee); 
    }

    public void removeEmployee(int id ){
Employee employeetoremove = null;

  for(Employee i : employeelist){
  if (i.getid()==id) {
     employeetoremove = i;

     break;
  }

  }
if (employeetoremove != null) {
    employeelist.remove(employeetoremove); 
}else{
    System.out.println("Employee did not exist");
}
    }

public void displayemployee(){
    for(Employee i : employeelist){
        System.out.println(i);
    }
}

}





public class main {
    public static void main(String[] args) {
     payrollsystem pr = new payrollsystem();

     fulltimeemployee emp1 = new fulltimeemployee(1, " aditya  ", 80000);
     parttimeemployee emp2 = new parttimeemployee("naman ", 2, 4, 100);
     
     pr.addEmployee(emp1);
     pr.addEmployee(emp2);
     
     System.out.println("Employee details : ");
     pr.displayemployee();

        System.out.println();

    }
}
