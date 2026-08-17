package ifelse.com;
import java.util.Scanner;

public class Positive {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		if(num>0) {
			System.out.println("positive number:" +num);
		}else if(num<0) {
			System.out.println("negative number:" +num);
		}else {
			System.out.println("number is zero:" +num);
		}
	}

}
