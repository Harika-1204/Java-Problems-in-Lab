package com.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class OnlineStudentPortalExc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		

		try {
			String str = null;
			System.out.println(str.length());
		} catch (NullPointerException e) {
			System.out.println("in catch");
			e.printStackTrace();
			sc.nextLine();

		}

		try {
			System.out.println("enter the age");
			int n = sc.nextInt();
			

			System.out.println("in try");
		} catch (InputMismatchException ie) {
			System.out.println("in catch");
			ie.printStackTrace();
			sc.nextLine();

		}
		
		try {
			System.out.println("enter the marks");
		int n1 = sc.nextInt();
		System.out.println("enter the subjects");
		int n2 = sc.nextInt();
		
			int total_marks = n1 / n2;
			System.out.println(total_marks);
		} catch (ArithmeticException ae) {
			ae.printStackTrace();
			sc.nextLine();
		}

	}

}
