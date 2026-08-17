package com.strings;
import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		String str=sc.nextLine();
		String pstr="";
		for(int i=0;i<str.length();i++) {
			char c1=str.charAt(i);
			pstr=c1+pstr;
			System.out.println(pstr);
			
		}
		

		if(str.equalsIgnoreCase(pstr)) {
			System.out.println("string is palindrome");
		}
		else {
			System.out.println("string is not palindrome");
		}

	}


}
