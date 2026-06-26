package com.Rishi;

public class MethodsDemo {
	//default
	public void Siri() {
		System.out.println("Hey How are you ");
	}
	
	//Parameters with arguments method
	public void add(int a, int b) {//Parameters
		System.out.println(a+b);
	}
	
	//The above methods is written with public and the below method is written with just static
	//The difference is that in the main method we don't have to write to call with the reference of obj
	
	//Method with return type
	static int square(int n) {
		return n*n;
	}
	
	//basic program even and odd with methods
	static void checkEvenOdd(int n) {
	if(n%2==0) {
		System.out.println("The number is Even");
	}
	else {
		System.out.println("The number is odd");
	}
	}
	
	public static void main(String[] args) {
		MethodsDemo obj = new MethodsDemo();
		obj.Siri();
		obj.add(10, 20); //Arguments
		System.out.println(square(5));
		checkEvenOdd(2);
	}
}
