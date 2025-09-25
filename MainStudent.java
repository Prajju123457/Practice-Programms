class  MainStudent
{
  public static void main(String[] args)
{
	Student.clgcode = 143;
	Student s1 = new Student();
	s1.studentname = "Ramesh";
	s1.studentid = 1;
	s1.percentage = 80.82;
	Student s2 = new Student();
	s2.studentname = "Suresh";
	s2.studentid = 2;
	s2.percentage = 83.82;
	Student s3 = new Student();
	s3.studentname = "Rajesh";
	s3.studentid = 3;
	s3.percentage = 90.82;
	s1.studentInfo();
	s2.studentInfo();
	s3.studentInfo();
}
}
class Student
{
static int clgcode;
String studentname;
int studentid;
double percentage;
void studentInfo()
{
System.out.println(clgcode+","+studentname+","+studentid+","+percentage);
}
}