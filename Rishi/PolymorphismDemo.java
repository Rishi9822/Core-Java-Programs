package com.Rishi;
//This can be called as Compile time Polymorphism and also Method Overloading 
class Calculator{
	public void add(int a, int b) {
		System.out.println(a+b);
	}
	public void add(int a, int b, int c) {
		System.out.println(a+b+c);
	}
}

public class PolymorphismDemo {
public static void main(String[] args) {
	Calculator C = new Calculator();
	C.add(10, 10);
	C.add(10, 10, 10);
}
}


//Method overriding and runtime polymorhism is same