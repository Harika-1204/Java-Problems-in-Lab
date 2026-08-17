package ifelse.com;
import java.util.Scanner;

public class PassorFail {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num>=35) {
			System.out.println("pass");
			
		}
		else {
			System.out.print("fail");
		}
		

	}

}
