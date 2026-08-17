package com.loops;

public class ProductDigits {

	public static void main(String[] args) {
		int num=123456;
		int product=1;
		while(num>0) {
		int digit=num%10;
		product=product*digit;
		num=num/10;
		}System.out.println("product of number:"+product);
	}

}
