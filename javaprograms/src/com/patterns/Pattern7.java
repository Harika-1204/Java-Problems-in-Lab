package com.patterns;

public class Pattern7 {
	static void reverse(int n) {
		int temp=n;
		int rev=0;
	while(n>0) {
		int digit=n%10;//1 4 1
		rev=rev*10+digit;//1 14 141
		n=n/10;// 1 0
		}
	System.out.println(rev);
	if(rev==temp) {
		System.out.println("palindrome");
		
	}else {
		System.out.println("not palindrome");
	}
		
	}

	public static void main(String[] args) {
		int n=123;
		Pattern7 p=new Pattern7();
		reverse(n);
		
		

		
	

	}

}
