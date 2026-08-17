//create three methods with return type area,volume,perimeter of a circle.
//allow the user to take input from the user.
//area=pi(r*r*r) pi=3.14
//v=4/3 pi(r*r*r)
//p=2(pi)r


package javaprograms.basics;

import java.util.Scanner;

public abstract class TestDemo {
	static double getPerimeterofArea(double r) {
		return Math.PI *r*r*r;
	}
	static double getPerimeterofVolume(double r) {
		return  4/3*3.14*r*r*r;
		
	}
	static double getPerimeterofCircle(double r) {
		return 2*3.14*r;
	}
	
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the area:");
		double area=sc.nextDouble();
		double peare=getPerimeterofArea(area);
		System.out.println("Perimeter of area:" +peare);
		System.out.println("enter the volume:");
		double volume=sc.nextDouble();
		double pevol=getPerimeterofVolume(volume);
		System.out.println("Perimeter of volume:" +pevol);
		System.out.println("enter of Circle:");
		double circle=sc.nextDouble();
		double peci=getPerimeterofVolume(circle);
		System.out.println("Perimeter of circle:" +peci);
		
		
		
		
		

	}

}
