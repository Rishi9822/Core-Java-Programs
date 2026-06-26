package com.Rishi;

class College{
	College(String CollegeName){
		System.out.println("College Name: " + CollegeName);
	}
}

class Department extends College{
	Department(String CollegeName, String DepartmentName){
		super(CollegeName);
		System.out.println("Department Name: " + DepartmentName);
	}
}

public class Task3 {
public static void main(String[] args) {
Department D = new Department("K.D.K", "Computer Science" );
}

}
