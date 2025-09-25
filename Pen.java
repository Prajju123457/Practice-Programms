class Pen
{
public static void main(String[] args)
{
PenDetails p1 = new PenDetails();
p1.cname = "Artline";
p1.price = 20.50;
p1.color = "black";
PenDetails p2 = new PenDetails();
p2.cname = "Camlin";
p2.price = 25.30;
p2.color = "blue";
System.out.println("Artline info");
System.out.println(p1.cname);
System.out.println(p1.price);
System.out.println(p1.color);
System.out.println();
System.out.println("Camlin info");
System.out.println(p2.cname);
System.out.println(p2.price);
System.out.println(p2.color);
}
}
class PenDetails
{
String cname;
double price;
String color;
}