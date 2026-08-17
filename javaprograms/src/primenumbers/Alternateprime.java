package primenumbers;
import java.util.Scanner;

public class Alternateprime {
	static boolean isprime(int n) {
		if(n==0||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
			
			
		}
		return true;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int count=0;
		System.out.println("Enter the number");
		
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(isprime(i)) {
				count++;
				if(count%2!=0) {
				System.out.print(i + " ");
				}
			}
		}
		
		

	}

}
