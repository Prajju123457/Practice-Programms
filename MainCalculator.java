class Calculator
{
  int v1;
  int v2;

  Calculator(int v1 , int v2)
  {
    this.v1 = v1;
    this.v2 = v2;
  }

   void add()
   {
	System.out.println(v1+v2);
   }
void sub()
{
System.out.println(v1-v2);
}
void prod()
{
System.out.println(v1*v2);
}
void quot()
{
System.out.println(v1/v2);
}
void rem()
{
System.out.println(v1%v2);
}
}
class MainCalculator
{
public static void main(String [] ar)
{
Calculator c1 = new Calculator(20,10);
c1.add();
c1.sub();
c1.prod();
c1.quot();
c1.rem();
System.out.println("----------------");
Calculator c2 = new Calculator(50,12);
c2.add();
c2.sub();
c2.prod();
c2.quot();
c2.rem();

}
}