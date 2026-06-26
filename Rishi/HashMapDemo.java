package com.Rishi;

import java.util.LinkedHashMap;
//collection framework is similar to this 


//Hash map is for similar names but different rollno

/*
 * 
public class HashMapDemo {
public static void main(String[] args) {
	HashMap<Integer, String> students = new HashMap<Integer, String>();
	students.put(101, "Rahul");
	students.put(102, "Vinit");
	students.put(103, "Amit");
	students.put(104, "Rahul");
	
	System.out.println(students);

	
	//overriding is there if the rollno is same and the name is different 
}
}

*/


//to prevent the insertion order we use LInkedHashMap instead of just HashMap
//LinkedHashMAp gurantees the proper order of large data



public class HashMapDemo {
public static void main(String[] args) {
	LinkedHashMap<Integer, String> students = new LinkedHashMap<Integer, String>();
	students.put(103, "Rahul");
	students.put(102, "Vinit");
	students.put(101, "Amit");
	students.put(104, "Rahul");
	
	System.out.println(students);

	
	//overriding is there if the rollno is same and the name is different 
}
}