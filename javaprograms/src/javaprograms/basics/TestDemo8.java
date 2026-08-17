//create a class restaurantbill take a fields
//customername,fooditem,quantity,price
//use parameterized constructor to intiallize the values
//create a method calculatebill to calculate and display final bill amount
//create 3objects for different customers to display their restaurantbill details.


package javaprograms.basics;

public class TestDemo8 {
	String CustomerName;
	String foodItem;
	double quantity;
	double price;
	TestDemo8(String CustomerName,String foodItem,double quantity,double price){
		System.out.println("restaurantbill called:");
		this.CustomerName=CustomerName;
		this.foodItem=foodItem;
		this.quantity=quantity;
		this.price=price;
	
		
	}
	

	public static void main(String[] args) {
		TestDemo8 t=new TestDemo8("hari","pizza",1,300);
		t.display();
		TestDemo8 t1=new TestDemo8("pandu","briyani",2,500);
		t1.display();
		TestDemo8 t2=new TestDemo8("chetan","fired rice",3,600);
		t2.display();
		
		
		
		
		
	}
	void display(){
		double total=quantity*price;
		System.out.println("CustomerName is:" +CustomerName);
		System.out.println("foodItem is:" +foodItem);
		System.out.println("quantity is:"+quantity);
		System.out.println("price is:"+price);
		System.out.println("total is:"+total);
		
	}

}
