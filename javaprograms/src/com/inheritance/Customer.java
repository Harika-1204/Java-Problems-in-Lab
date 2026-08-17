package com.inheritance;
import java.util.Scanner;
class RegularCustomer implements Discount{

	@Override
	public void discount() {
		System.out.println("regular customer");
		
	}
	class PremiumCustomer implements Discount{
		@Override
		public void discount() {
			System.out.println("premium customer");
		
	}
		class VipCustomer implements Discount{
			@Override
			public void discount() {
				System.out.println("vip customer");
			
		}
	
}
	}
}
public class Customer {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount:");
		double amount=sc.nextDouble();
		System.out.println("1.Regular customer");
		System.out.println("2.Premium customer");
		System.out.println("3.Vip customer");
		System.out.println("enter the choice");
		int choice=sc.nextInt();
		
		switch(choice) {
		case1->
		RegularCustomer r=new RegularCustomer();
		r.discount();
		case2->
		PremiumCustomer p=new PremiumCustomer();
		r.discount();
		case3->s
		VipCustomer v=new VipCustomer();
		r.discount();
		
			
			
		
		
		}
		
				

	}

}
