package com.Rishi;

//use string builder and string buffer

//with these we can make the string mutable
public class StringMutable {
public static void main(String[] args) {
	
	StringBuilder sb = new StringBuilder("Java");
	sb.append("Programming");
	sb.insert(0,  "Learn");
	sb.replace(6, 10, "Core");
	sb.delete(0, 6);
	sb.reverse();
	
	System.out.println(sb);
}
}
