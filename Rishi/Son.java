package com.Rishi;

//MultiLevel-Inheritence 
class GrandFather{
	public void plot() {
		System.out.println("5Cr");
	}
}

class Father extends GrandFather{
	public void car() {
		System.out.println("BMW");
	}
}

public class Son extends Father {
 public static void main(String[] args) {
	Son Rishi = new Son();
	Rishi.plot();
	Rishi.car();
}
}
