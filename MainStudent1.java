class Student
{
String name;
int id;
int age;
Student(String n , int sid , int sage)
{
name = n;
id = sid;
age = sage;
}

void studInfo()
{
System.out.println("The student details are as follows");
System.out.println("The name of the student is "+name);
System.out.println("The id of the student is "+id);
System.out.println("The age of the student is "+age);
}
}
class MainStudent1
{
public static void main(String[] a)
{
Student s1 = new Student("Prajwal",1,20);
Student s2 = new Student("Ramesh",2,21);
Student s3 = new Student("Suresh",3,40);

System.out.println("The first student details are as follows");
s1.studInfo();
System.out.println("----------------------------");
System.out.println("The second student details are as follows");
s2.studInfo();
System.out.println("----------------------------");
System.out.println("The third student details are as follows");
s3.studInfo();
System.out.println("----------------------------");

}
}