package com.Rishi;


//Immutable means that the string cannot be changed 
public class StringImmutable {
public static void main(String[] args) {
	String name = "Java";
	name.concat("Programming");
	System.out.println(name);
	
	String text = "";
	
	for(int i = 1; i<= 5; i++) {
		text = text + i;
	}
	System.out.println(text);
}
}
