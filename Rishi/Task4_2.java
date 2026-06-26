package com.Rishi;

abstract class Notification{
	abstract void sendMessage();
}

class EmailNotification extends Notification{
	void sendMessage(){
	System.out.println("This Message is sent from the Email");
	}
}

class SMSNotification extends Notification{
	void sendMessage(){
		System.out.println("This Message is Sent through SMS");
	}
}

public class Task4_2 {
public static void main(String[] args) {
	EmailNotification Email = new EmailNotification();
	SMSNotification SMS = new SMSNotification();
	
	Email.sendMessage();
	SMS.sendMessage();
}
}


//interface is 100 percent of the abstraction