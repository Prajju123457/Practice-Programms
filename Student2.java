class StudentInfo
{
int id;
String name;
int age;
String gender;
void studentInfo()
{
System.out.println("The Student details are as follows");
System.out.println("The studentid is "+id);
System.out.println("The student name is "+name);
System.out.println("The student age is" +age);
System.out.println("The gender of the student is "+gender);
System.out.println("-----------------------------");
}
}
class Student2
{
public static void main(String[] args)
{
StudentInfo s1 = new StudentInfo();
s1.id = 1;
s1.name = "Prajwal";
s1.age = 22;
s1.gender = "Male";
StudentInfo s2 = new StudentInfo();
s2.id = 2;
s2.name = "Harshith";
s2.age = 22;
s2.gender = "Female";
StudentInfo s3 = new StudentInfo();
s3.id = 3;
s3.name = "Supreeth";
s3.age = 22;
s3.gender = "Male";
s1.studentInfo();
s2.studentInfo();
s3.studentInfo();
}
}

