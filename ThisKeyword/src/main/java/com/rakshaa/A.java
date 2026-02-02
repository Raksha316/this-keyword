package com.rakshaa;
public class A {
	String name;
	int id;
	
	A(String name, int id){
		this.name=name;
		this.id=id;
	}
	void displayData() {
		System.out.println("Name :"+name+" "+ "ID :" +id );
	}
     public static void main(String[] args) {
    	 
    	 A a1 = new A("ragav",10);
    	 
    	 a1.displayData();
	
}
}
