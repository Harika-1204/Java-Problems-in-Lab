package javaprograms.basics;

import java.util.Scanner;

public class TestDemocalculate6 {
	static double calculateSimpleInterest(double p,double t,double r) {
		return p*t*r/100;
		}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the first:");
		double principle=sc.nextDouble();
		
		
		System.out.println("enter the second:");
		double rate=sc.nextDouble();
		
		System.out.println("enter the third:");
		double time=sc.nextDouble();
		
		double s1=calculateSimpleInterest(principle,time,rate);
		System.out.println(s1);
		
		
		
	}

}
