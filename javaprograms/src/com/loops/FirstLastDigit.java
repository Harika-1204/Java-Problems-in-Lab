package com.loops;

public class FirstLastDigit {

	public static void main(String[] args) {
		int num=1234;
		int first_digit;
		int last_digit;
		first_digit=num;
		while(first_digit>=10) {
			first_digit=first_digit/10;
			
			
		}
		last_digit=num%10;
	System.out.println("first digit is"+first_digit);
	System.out.println("last digit is "+last_digit);
	}

}
