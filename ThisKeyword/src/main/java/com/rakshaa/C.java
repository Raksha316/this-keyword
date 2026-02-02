package com.rakshaa;
class D {
	int a=10;
	
	void m1() {
		System.out.println("m1 method inside the class a");	
	}
}

class E  extends D{
	int b=20;
	
	void m2() {
		System.out.println("m2 method inside the class B");
	}
}

public class C{
	public static void main(String[] args) {
		D a1 = new D();
		System.out.println("a= "+a1.a);
		a1.m1();
		
		E b1 = new E();
		System.out.println("b= "+b1.a);
		b1.m2();
		
	}
}

