//create a class car field->brand,price
//constructor-->initialize values of variables=object
//display->print details

package javaprograms.basics;

public class Car {
	String Brand;
	double price;
	Car() {
		Brand="ABM";
		price=10000.00;
		System.out.println("No arg constructor called:");
		display();
	}
	
	public static void main(String[] args) {
		System.out.println("main method started:");
		Car c=new Car();

		
		
	}
	void display() {
		System.out.println("car brand:"+Brand);
		System.out.println("car price:"+price);
	}

}
