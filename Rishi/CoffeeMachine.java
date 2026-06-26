package com.Rishi;


//String builder is  thread safe and string buffer is not thread safe


/*
class BoilWater extends Thread{
	public void run() {
		System.out.println("Boiling Water");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class HeatMilk extends Thread{
	public void run() {
		//we can Manipulate the time 
		
		try {
			System.out.println("Heating Milk");
			Thread.sleep(8000);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}

class GrindCoffee extends Thread{
	public void run() {
		System.out.println("Grinding Coffee");
	}
}

public class CoffeeMachine {
public static void main(String[] args) {
	BoilWater t1 = new BoilWater();
	HeatMilk t2 = new HeatMilk();
	GrindCoffee t3 = new GrindCoffee();
	
	t1.start();
	t2.start();
	t3.start();
}
}

*/

public class CoffeeMachine{
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Boiling Water...");
		Thread.sleep(5000);
		
		System.out.println("Heating Milk...");
		Thread.sleep(5000);
		
		System.out.println("Grinding Coffee...");
		Thread.sleep(5000);
	
		System.out.println("Coffee is Ready");
	}
}
