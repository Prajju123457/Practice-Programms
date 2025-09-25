class Furniture
{
int a = 20;
int b = 40;
void getFur()
{
System.out.println("Furniture object created");
}
}

class Chair extends Furniture
{
int x = 35;
int y = 45;
void getChair()
{
System.out.println("Chair is a type of Furniture");
}
}
class IsA
{
public static void main(String [] arhs)
{
Chair c1 = new Chair();
System.out.println(c1.x);
System.out.println(c1.y);
System.out.println(c1.a);
System.out.println(c1.b);
c1.getChair();
c1.getFur();
}

}