package com.exceptions;
import java.util.Scanner;

public class StringConInt {

	public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	try {
	System.out.println("enter the first number");
	String a=sc.next();
	System.out.println("enter the second number");
	String b=sc.next();
	int n1=Integer.valueOf(a);
	int n2=Integer.valueOf(b);
	System.out.println(n1/n2);
	}
	catch(NumberFormatException|ArithmeticException e){
		System.out.println(e.getMessage());
	}
	}

}
