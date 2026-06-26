package com.Rishi;
//Encapsulation Task 1


/*
class Employee{
	private int employeeId;
	private String employeeName;
	private int salary;
	
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	} 
}


public class Task4 {
public static void main(String[] args) {
	Employee E = new Employee();
	E.setEmployeeId(55321);
	E.setEmployeeName("Rishi");
	E.setSalary(1000000);
	
	System.out.println("Employee id: " + E.getEmployeeId());
	System.out.println("Employee Name: " + E.getEmployeeName());
	System.out.println("Employee Salary: " + E.getSalary());

	
}
}
*/



//Polymorphism Task 

/*
class areaCalculation{
void areaSquare(int side){
	System.out.println(side*side);
}

void areaRectangle(int length, int breadth) {
	System.out.println(length*breadth);
}
}

public class Task4{
	public static void main(String[] args) {
		areaCalculation A = new areaCalculation();
		A.areaSquare(5);
		A.areaRectangle(12, 12);
	}
}
*/


class Employee{
	void work() {
		System.out.println("Most of the company employees are Developers");
	}
}

class Developer extends Employee{
	void work() {
		System.out.println("Yes we are in Majority ");
	}
}

public class Task4{
	public static void main(String[] args) {
		Employee E = new Employee();
		Developer D = new Developer();
		E.work();
		D.work();
	}
	
}
