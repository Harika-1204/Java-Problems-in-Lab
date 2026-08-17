package com.strings;
import java.util.Scanner;

public class NonRepeatedChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	System.out.println("enter the string");
	String str=sc.next();
	boolean status=false;
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(str.indexOf(ch)==str.lastIndexOf(ch)) {
			System.out.println("the non-repeated string " +ch);
			status=true;
			break;
			
		}
		
		
	}

	}

}
