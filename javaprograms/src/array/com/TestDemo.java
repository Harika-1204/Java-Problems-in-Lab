package array.com;
import java.util.Scanner;

public class TestDemo {
	void reversearray(int[] arr,int start,int end) {
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}
	void rotationalarray(int[] arr,r) {
		
	}

	public static void main(String[] args) {
		int[] arr= {0,1,0,3,12};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the how manys times to rotate");
		int r=sc.nextInt();
		rotationalarray(arr,r);
		
		

	}

}
