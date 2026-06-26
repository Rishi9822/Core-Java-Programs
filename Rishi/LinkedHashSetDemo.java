package com.Rishi;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> students = new LinkedHashSet<String>();
		students.add("Rahul");
		students.add("Amit");
		students.add("Rahul");
		students.add("Vinit");
		
		System.out.println(students);
}
}
