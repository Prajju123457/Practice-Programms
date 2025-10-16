package com.mr360.abst;

abstract public class Person {
	String name;
	long mob;
	String email;
	
	Person(String name , long mob , String email)
	{
		this.name = name;
		this.mob = mob;
		this.email = email;
		
	}
	
	abstract public void details();
}

