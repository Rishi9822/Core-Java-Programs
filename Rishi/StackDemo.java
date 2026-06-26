package com.Rishi;

import java.util.Stack;

public class StackDemo {
public static void main(String[] args) {
	Stack<String> books = new Stack<String>();
	books.push("Java");
	books.push("Python");
	books.push("C++");
	
	System.out.println("Books in Stack: " + books);
	
	//Top Book
	System.out.println("Top Book: " + books.peek());
	
	//Remove Books
	System.out.println("Removed Book: " + books.pop());
	
	
//Remaining Books
	System.out.println("Remaining Books: " + books);
}
}
