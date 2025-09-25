class Student
{
int sid;
String name ;
double fees ;

Student()
{
System.out.println("Student object created");
}
Student(int sid)
{
this();
this.sid = sid;
}
Student(int sid , String name)
{
this(sid);
this.name = name;
}
Student(int sid , String name , double fees)
{
this(sid , name);
this.fees = fees;
}
void Student()
{
System.out.println("id is"+sid);
System.out.println("Student name is "+name);
System.out.println("Student fees is" +fees);
}

}

class MainStudent2
{
public static void main(String [] args)
{
Student s1 = new Student();
Student s2 = new Student(123);
Student s3 = new Student(124 , "Prajju");
Student s4 = new Student(125 , "Rajesh" , 8098.3);
s1.Student();
s2.Student();
s3.Student();
s4.Student();
}
}