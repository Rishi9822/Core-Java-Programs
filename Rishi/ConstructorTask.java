package com.Rishi;

public class ConstructorTask {
	
ConstructorTask(int a, int b) {
	System.out.println(a+b);
	System.out.println(a*b);
}
public static void main(String[] args) {
	ConstructorTask obj = new ConstructorTask(10, 20);
}
}
