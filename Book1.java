class Bookinfo
{
String brand;
double price;
double pages;
String type;
void bookInfo()
{
System.out.println("The book Details");
System.out.println("The brand of the book is"+brand);
System.out.println("The price of the book is"+price);
System.out.println("The pages of the book is"+pages);
System.out.println("The type of the book is"+type);
System.out.println("-----------------------");
}
}
class Book1
{
public static void main(String[] args)
{
Bookinfo b1 = new Bookinfo();
b1.brand = "Aruns";
b1.price = 25;
b1.pages = 140;
b1.type = "Ruled";
Bookinfo b2 = new Bookinfo();
b2.brand = "Sapna";
b2.price = 30;
b2.pages = 180;
b2.type = "UnRuled";
Bookinfo b3 = new Bookinfo();
b3.brand = "Classmate";
b3.price = 90;
b3.pages = 370;
b3.type = "Ruled";
b1.bookInfo();
b2.bookInfo();
b3.bookInfo();
}
}
