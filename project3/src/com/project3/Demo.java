package com.project3;



public class Demo {
	int age;
	String name;
	
	public Demo() {
	
	System.out.println("default");
}
public Demo(int age,String name) {

	this.age=age;
	this.name=name;
	
}
	public void show() {
	
		System.out.println("Age::::"+age+"Name::::"+name);
	}
	
	public static void main(String[] args) {
		Demo obj1=new Demo();  // default constructor
		Demo obj2=new Demo(20,"ravi"); 
	// parameter constructor
		obj2.show();  // calling show
	}
}
