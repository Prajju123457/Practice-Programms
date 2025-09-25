class Ex
{
static void display(double x)
{
System.out.println("X value is "+x);
}
static void execute(byte num)
{
System.out.println("num is "+num);
}
public static void main(String[] args)
{
display(3943543.32455);
display(40.3434f);
display(34567l);
display(324567);
short x = 234;
display(x);
byte y = 23;
display(y);
display('A');


byte a =+ 23;
execute(a);
short b = 234 ; 
execute((byte)b);
execute((byte)304);
execute((byte)12345);
execute((byte)1223.32f);
execute((byte)123456.98765);
execute((byte)'A');

}

}