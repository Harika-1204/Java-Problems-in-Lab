package operations;
import java.util.Scanner;

public class TestVowel {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a vowel:");
		char c=sc.next().charAt(0);
		char ch=Character.toLowerCase(c);
		if( ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			System.out.println("number is vowel");
		}else {
			System.out.println("number is not a vowel");
		}
		
	}

}
