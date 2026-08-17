package operations;
import java.util.Scanner;

public class TestEvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();
		if((num&1)==0) {
			System.out.println("even number:");
		}
		else {
			System.out.println("odd number:");
		}
		
	}

}
