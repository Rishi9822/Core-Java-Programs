package com.Rishi;

class Student{
	private String name;
	private int age;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
}

public class EncapsulationDemo {
public static void main(String[] args) {
	

	Student S = new Student();
	S.setName("Rishi");
	S.setAge(21);
	
	System.out.println(S.getName());
	System.out.println(S.getAge());
}
}
