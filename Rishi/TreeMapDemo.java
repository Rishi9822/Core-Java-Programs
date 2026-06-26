package com.Rishi;

import java.util.TreeMap;

public class TreeMapDemo {
public static void main(String[] args) {
	
	TreeMap<Integer, String> students = new TreeMap<Integer, String>();
	students.put(103, "Amit");
	students.put(101, "Sohail");
	students.put(102, "Rishi");
	
	
	System.out.println(students);
}
}
