//write a java program using methods to accept marks of 3 subjects, calculate total and average marks and display student details.

package javaprograms.basics;
import java.util.Scanner;


public class Calculator {
	static void display() {
		Scanner sc= new Scanner(System.in);
		System.out.println("first student marks");
		int x=sc.nextInt();
		System.out.println("second student marks");
		int y=sc.nextInt();
		System.out.println("third student marks");
		int z=sc.nextInt();
		total(x,y,z);
		total1(x,y,z);
		
		
	}
	static void total(int a,int b,int c) {
		int total_marks= a + b + c;
		System.out.println("total_marks:" +total_marks);
	}
	static void total1(int a,int b,int c) {
		int average_marks=(a + b + c) / 3;
		System.out.println("average_marks:" +average_marks);
	}

	public static void main(String[] args) {
		display();
		

	}

}
