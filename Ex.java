class MEx
{
 void display(double x)
{
System.out.println("X value is "+x);
}
 void execute(byte num)
{
System.out.println("num is "+num);
}
}

class Ex
{
public static void main(String[] args)
{
MEx m = new MEx();
m.display(3943543.32455);
m.display(40.3434f);
m.display(34567l);
m.display(324567);
short x = 234;
m.display(x);
byte y = 23;
m.display(y);
m.display('A');


byte a = 23;
m.execute(a);
short b = 234 ; 
m.execute((byte)b);
m.execute((byte)304);
m.execute((byte)12345);
m.execute((byte)1223.32f);
m.execute((byte)123456.98765);
m.execute((byte)'A');

}

}