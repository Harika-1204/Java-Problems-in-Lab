package array.com;

public class MissingNumbers {

	public static void main(String[] args) {
		int n=12;
		int[] arr= {1,3,4,6,8,9,12};
		
		for(int i=1;i<=n;i++) {
			boolean status=true;
			
			for(int j=0;j<arr.length;j++) {
				if(arr[j]==i) {
			status=false;
		}
		
		
			}
			if(status) {
				System.out.println(i);
			}
		}
	}
}
