package com.Rishi;

class FuelLoading extends Thread{
public void run() {
try {
	System.out.println("Fuel Loading Started...");
	Thread.sleep(3000);
	
	System.out.println("Fuel Loading Completed ");
} catch (Exception e) {
	// TODO: handle exception
	System.out.println(e);
}	
}
}

class WeatherCheck extends Thread{
	public void run() {
		try {
			System.out.println("Checking the Weather...");
			Thread.sleep(3000);
			
			System.out.println("Weather is clear");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}
}

class NavigationSystem extends Thread{
	public void run() {
		try {
			System.out.println("Starting Navigation System...");
			Thread.sleep(3000);
			
			System.out.println("Navigation Ready");
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}
}


public class ThreadExample {
public static void main(String[] args) {
	FuelLoading F = new FuelLoading();
	WeatherCheck W = new WeatherCheck();
	NavigationSystem N = new NavigationSystem();
	
	F.start();
	W.start();
	N.start();
	
	try {
		F.join();
		W.join();
		N.join();
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println(e);
	}
	
	System.out.println("\n All System Ready");
	System.out.println("Launching in...");
	
	
	try {
		Thread.sleep(1000);
		System.out.println("3");
		Thread.sleep(1000);
		System.out.println("2");
		Thread.sleep(1000);
		System.out.println("1");
		Thread.sleep(1000);
		System.out.println("Rocket Launched Successfully");
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println(e);
	}
	
	
}
}
