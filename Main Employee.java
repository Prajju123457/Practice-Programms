class Employee
{
 int id;
 String name;
 double salary;

   Employee(int id , String name, double salary)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
   Employee(int id , double salary, String name)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
   Employee(String name, int id, double salary)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
   Employee(double salary , String name , int id)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
      Employee(double salary , int id , String name)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
      Employee(double salary , String name , int id)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
      Employee(String name , double salary , int id)
   {
    this.id = id;
    this.name = name;
    this.salary = salary;
   }
      Employee()
   {
       }

void employeeInfo()
{
System.out.println("id is"+id);
System.out.println("Name is"+name);
System.out.println("salary is"+salary);
}
}


class MainEmployee
{
public static void main(String[] args)
{
Employee e1 = new Employee(1 , "Prajju" , 1234);
e1.employeeInfo();

Employee e2 = new Employee(2 , 234567,"Prajwal");
Employee e3 = new Employee()
}
}