class Person
{
String name;
int age;

Person(String name , int age)
{
this.name = name;
this.age = age;
System.out.println("name"+name);
System.out.println("age"+age);

}
}

class Employee extends Person
{
int eid;
String dept;
double salary;
Employee(String name , int age , int eid , String dept , double salary)
{
super(name , age);
this.eid = eid;
this.dept = dept;
this.salary = salary;
System.out.println("eid"+eid);
System.out.println("dept"+dept);
System.out.println("salary"+salary);


}
}

class MainPerson
{
public static void main(String[] args)
{
System.out.println("MMS");
Employee e1 = new Employee("Prajwal" , 22 , 1 , "AIML" , 89000);
}
}