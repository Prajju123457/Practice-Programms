class Catalogue
{
int id;
String name;
String book;

Catalogue(int id , String name , String book)
{
this.id = id;
this.name = name;
this.book = book;
}

void catalogueInfo()
{
System.out.println("The id of the catalogue is"+id);
System.out.println("The name of the catalogue is"+name);
System.out.println("The book of the catalogue is"+book);
}
}

class Library
{
int number;
String section;
Catalogue catalogue;
Library(int number , String section , Catalogue catalogue)
{
this.number = number;
this.section = section;
this.catalogue = catalogue;
}
void libraryInfo()
{
System.out.println("The library number is"+number);
System.out.println("The section is"+section);
catalogue.catalogueInfo();
}
}

class MainClass4
{
public static void main(String[] args)
{
Catalogue c1 = new Catalogue(1 , "abc" , "qwe");
Library l1 = new Library(2 , "a2" , c1);
Library l2 = new Library(3 , "a3" , c1);
l1.libraryInfo();
l2.libraryInfo();
}
}