class Piller
{
void display(int a , char ch)
{
System.out.println(a+","+ch);
}
void display(char ch , int a)
{
System.out.println(ch+","+a);
}
}

class MainPiller
{
public static void main(String[] args)
{
Piller p1 = new Piller();
p1.display(2,'A');
p1.display('A',2);
//p1.display(2,2); Compile time error
//p1.display('A','a');Ambiguos Statement
}
}