package operations;
import java.util.Scanner;

public class TestSwitchDemo {

	public static void main(String[] args) {
		System.out.println("Calculator values");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int n1=sc.nextInt();
		System.out.println("Second number:");
		int n2=sc.nextInt();
		System.out.println("enter a symbol:");
		String symb=sc.next();
		switch(symb){
		case "+":
			System.out.println("Addition" +(n1+n2));
		case "-":
			System.out.println("Subtraction" +(n1-n2));
		case "*":
			System.out.println("Multiplication"+(n1*n2));
		case "/":
			System.out.println("Division" +(n1/n2));
		case "%":
			System.out.println("Modulus" +(n1%n2));
			
		}
	}

}
