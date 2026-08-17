package array.com;

public class DiagonalSum {

	public static void main(String[] args) {
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		
		 int n=arr.length-1;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i][i];
			sum=sum+arr[i][n-i];
	
		}
		if(n%2==0) {
			sum=sum-arr[n/2][n/2];
			System.out.println(sum);
			
		}
	}

}
