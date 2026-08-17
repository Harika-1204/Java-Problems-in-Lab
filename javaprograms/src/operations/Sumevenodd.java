package operations;
import java.util.Scanner;

public class Sumevenodd {
	 static boolean Evenodd(int n) {
		if(n==0) {
			return true;
		}
		if(n==1) {
			return false;
		}
		return Evenodd(n-2);
		
	 }

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		if(Evenodd(n)) {
			 System.out.println("number is even");
		 }else {
			 System.out.println("number is odd");
		 }
	
		
		Evenodd(n);
	
	
		
	}

}
