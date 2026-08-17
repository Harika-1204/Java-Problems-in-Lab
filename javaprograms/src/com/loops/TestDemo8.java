package com.loops;

public class TestDemo8 {

	public static void main(String[] args) {
		int num=6758;
		
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum=sum+digit;
		
			num=num/10;
			
		}
System.out.println("digit of number:" +sum);
	}

}
