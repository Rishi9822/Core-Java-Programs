package com.Rishi;


interface  ATM1{
	void withdraw();
	void show();
}
class axis implements ATM1{
	public void withdraw() {
		System.out.println("Money Withdrawn Successfully");
	}
	
	public void show() {
		System.out.println("The Amount: ");
	}
}
public class InterfaceDemo {
	public static void main(String[] args) {
axis a = new axis();
a.withdraw();
a.show();
}
}