package com.exceptions;
import java.util.Scanner;

public class ProductDiscountCalculation {

	public static void main(String[] args) {
		
		boolean valid=false;
		while(!valid) {
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter the price");
			int price=sc.nextInt();
			System.out.println("enter the discount");
			double discount=sc.nextDouble();
			double DiscountAmount=price*(discount/100);
			double total=price-DiscountAmount;
			System.out.println(DiscountAmount);
			System.out.println(total);
			valid=true;
			
		}
		catch(Exception e) {
			System.out.println("input is invalid");
		}
		finally {
			System.out.println("shopping is completed");
		}
		
		}
	}

}