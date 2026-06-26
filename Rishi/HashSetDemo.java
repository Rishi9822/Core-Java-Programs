package com.Rishi;

import java.util.HashSet;


//HashSet Does not print similar string repeatedly 
public class HashSetDemo {
public static void main(String[] args) {
	HashSet<String> students = new HashSet<String>();
	students.add("Rahul");
	students.add("Amit");
	students.add("Rahul");
	students.add("Vinit");
	
	System.out.println(students);
}
}
