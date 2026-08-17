package com.exceptions;
 import java.util.Scanner;

public class ArthmeticException {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no:");
		int n=sc.nextInt();
		System.out.println("enter the no:");
		int n1=sc.nextInt();
		int[] arr= {1,2,3,4};
		try {
			System.out.println(n/n1);
		}
		catch(Exception e) {
			e.printStackTrace();
			}
		try {
			for(int i=0;i<=arr.length;i++) {
				System.out.println(arr[i] + " ");
			}
		}
			
		}
		}

}
