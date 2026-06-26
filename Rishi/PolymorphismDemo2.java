package com.Rishi;

//This is called as Runtime Polymorphism and also as Method Overriding 
class Women{
	void work(){
		System.out.println("Women is working ");
	}
}

class Teacher extends Women{
	void work() {
		System.out.println("Teacher is Teaching ");
	}
}

public class PolymorphismDemo2 {
public static void main(String[] args) {
	Women W = new Women();
	W.work();
}
}
