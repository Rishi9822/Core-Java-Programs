package com.Rishi;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class CollectionFramework {
public static void main(String[] args) {
	ArrayList<String> Student = new ArrayList<String>();
	Student.add("Amit");
	Student.add("Rishi");
	Student.add("Ritesh");
	System.out.println(Student);
	
	LinkedList<Integer> rollno = new LinkedList<Integer>();
	rollno.add(10);
	rollno.add(15);
	rollno.add(20);
	System.out.println(rollno);
	
	
	//vector is Thread safe
	Vector<String> names = new Vector<String>();
	names.add("Om");
	names.add("Jai");
	names.add("Rishi");
	System.out.println(names);

}
}
