//write a program using return type methods to perform operations(Addition,Multiplication,sub,div)

package javaprograms.basics;

import java.util.Scanner;

public class Methods1 {
	int addition(int a, int b) {
		return a + b;
	}

	int subtraction(int a, int b) {
		return a - b;
	}

	int multiplication(int a, int b) {
		return a * b;
	}

	int division(int a, int b) {
		return a % b;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first number:");
		int n1 = sc.nextInt();
		System.out.println("enter the second number:");
		int n2 = sc.nextInt();
		Methods1 m1=new Methods1();
	System.out.println("addition:"+ (m1.addition(n1, n2)));
	System.out.println("subtraction:"+ (m1.subtraction(n1, n2)));
	System.out.println("multiplication:"+ (m1.multiplication(n1, n2)));
	
	System.out.println("division:"+ (m1.division(n1, n2)));
	
	
  }

}


