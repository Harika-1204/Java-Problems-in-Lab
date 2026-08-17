package ifelse.com;
import java.util.Scanner;

public class LargestNumber {
	public static void main(String[] args) {

	Scanner sc=new Scanner(System.in);
	System.out.println("enter the first number");
	int num=sc.nextInt();
	System.out.println("enter the second number:");
	int num1=sc.nextInt();
	if(num>num1) {
		System.out.println("largest number");
	}else {
		System.out.println("not largest number");
	}
	
	}
}
	