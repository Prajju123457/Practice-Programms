package com.mr360.abst;

public class Employee extends Person {
int id;
String cname;
double sal;

Employee(String name , long mob , String email,int id , String cname , double sal){
	super(name,mob,email);
	this.id = id;
	this.cname=cname;
	this.sal = sal;
}
public void work()
{
	System.out.println(name+" is working ");
}
@Override
public void details() {
	System.out.println("The emp name is: "+super.name);
	System.out.println("The mobile number is: "+super.mob);
	System.out.println("The email is: "+super.email);
	System.out.println("Th e id is"+this.id);
	System.out.println("The company name is"+this.cname);
	System.out.println("The salary is"+this.sal);
}
}
