package operations;
import java.math.BigInteger;
import java.util.Scanner;

public class Factorialnumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		BigInteger fact=new BigInteger("1");
		for(int i=1;i<=n;i++) {
			fact=fact.multiply(BigInteger.valueOf(i));
			
			
		}
		System.out.println("factorial is " +fact);
		
		

	}

}
