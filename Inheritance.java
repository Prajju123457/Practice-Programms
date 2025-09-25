class Person
{
String name;
int age;
void personInfo()
{
System.out.println("name is"+name);
System.out.println("age is"+age);
}
void sleep()
{
System.out.println("Sleeping");
}
void eat(){
System.out.println("Eating....");
}

}

class Student extends Person
{
int sid;
double percentage;

void studInfo()
{
//System.out.println(name);
//System.out.println(age);
System.out.println("Id is"+sid);
System.out.println("Per is"+percentage);
}
}
class Inheritance
{
public static void main(String[] ar)
{
Student s1 = new Student();
System.out.println(s1.name);
System.out.println(s1.age);
System.out.println(s1.sid);
System.out.println(s1.percentage);
s1.sleep();
s1.eat();
s1.studInfo();
}

}