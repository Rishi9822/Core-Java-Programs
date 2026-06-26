package com.Rishi;

//single-Inheritence

class Dad{
	public void House() {
		System.out.println("1Cr");
	}
	public void car() {
		System.out.println("Skoda");
	}
}

public class Child extends Dad{
	public static void main(String[] args) {
		Child Rishi = new Child();
		Rishi.House();
		Rishi.car();

	}
}
