package com.Rishi;

public class Task2 {
	
	public void findLargest(int a, int b) {
		if(a>b) {
			System.out.println("The greatest number " + a);
		}
		else {
			System.out.println("The greatest number " + b);
		}
	}
	
public static void main(String[] args) {
	Task2 obj = new Task2();
	obj.findLargest(10,20);
}
}
