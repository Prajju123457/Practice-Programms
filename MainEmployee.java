class Employee
{
int eid;
String name;
int salary;

 Employee(int eid , String name , int salary)
  {
     this.eid = eid;
     this.name = name;
     this.salary = salary;	
  }

 void employeeInfo()
  {
     System.out.println("The id is " +eid);
     System.out.println("The name is " +name);
     System.out.println("The salary is " +salary);
     System.out.println("---------------------------");
  }
}
class MainEmployee
{
public static void main(String[] args)
{
System.out.println("Main Method Started");
Employee e1 = new Employee(123 , "Prajwal" , 1000000);
Employee e2 = new Employee(124 , "Ramesh" , 2300);
Employee e3 = new Employee(125 , "Suresh" , 5000);
e1.employeeInfo();
e2.employeeInfo();
e3.employeeInfo();
}
}

