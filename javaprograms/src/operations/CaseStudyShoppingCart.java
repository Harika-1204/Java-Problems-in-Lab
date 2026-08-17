package operations;
import java.util.Scanner;

public class CaseStudyShoppingCart {
	double price;
	int quantity;
	int items=0;
	CaseStudyShoppingCart(double price,int quantity){
		this.price=price;
		this.quantity=quantity;
		items++;
	}
	 double totalamount(){
		 
		return price*quantity;
	}
	 double totaldiscount() {
		 
		 return (totalamount()/1500)*300;
	 }
	 double finalamount() {
		 
		 return totalamount()-totaldiscount();
		 
	 }
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the price:");
		double price=sc.nextDouble();
		System.out.println("Enter the Quantity:");
		int quantity=sc.nextInt();
		CaseStudyShoppingCart c=new CaseStudyShoppingCart(500,3);
		c.show();
		
		
		

	}
	void show() {
		System.out.println("price is:" +price);
		System.out.println("quantity is"+quantity);
		System.out.println("total amount is:"+totalamount());
		System.out.println("total discount is:"+totaldiscount());
		System.out.println("total final payable amount is:"+finalamount());
		
	}
	
}
