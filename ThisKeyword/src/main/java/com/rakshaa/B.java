package com.rakshaa;
import java.util.Scanner;
public class B {
	
	private int a;
	
	public void setA(int a){ //setter method
	  this.a = a;
	}
	  
	public int getA() { //getter method
		return a;
	}
	
	public static void main(String[] args) {
		 
		B d1 = new B();
		  d1.setA(10);
		System.out.println(d1.getA());
	}
	

}
