package com.Rishi;

public class ExceptionHandlingDemo {
public static void main(String[] args) {
	
	int x = 10;
	int y = 0;
	try {
		int result = x/y;
		//Risky code is written here
		System.out.println(result);
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println("Cannot Divide by 0");
	}
	
}
}
