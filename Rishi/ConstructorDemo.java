package com.Rishi;

public class ConstructorDemo {
	
//ConstructorDemo() {
//	System.out.println("Hello I'm Constructor");
//}

	ConstructorDemo() {
		System.out.println("Default");
	}
	
	ConstructorDemo(String name) {
		System.out.println("Name: " + name);
	}
	
	ConstructorDemo(String name, int age ) {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
	
public static void main(String[] args) {
	ConstructorDemo obj = new ConstructorDemo();
	ConstructorDemo obj1 = new ConstructorDemo("Rishi");
	ConstructorDemo obj2 = new ConstructorDemo("Rishi", 21);

}

}
