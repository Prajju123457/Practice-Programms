class Student
{
int sid; 
String name;
Course course;

Student(int sid , String name , Course course)
{
this.sid = sid;
this.name = name;
this.course = course;
}
void studentInfo()
{
System.out.println("Ihe id is"+sid);
System.out.println("THe name is"+name);
course.courseInfo();
}
}

class Course
{
int id;
String cname;
double fees;

Course(int id , String cname , double fees)
{
this.id = id;
this.cname = cname;
this.fees = fees;
}

void courseInfo()
{
System.out.println("The id is"+id);
System.out.println("The course name is"+cname);
System.out.println("The course fees is"+fees);
}
}


class MainClass1
{
public static void main(String[] ar)
{
Course c = new Course(1 , "Java" , 30000);
Student s1 = new Student(123 , "Prajju" , c );
s1.studentInfo();
}
}