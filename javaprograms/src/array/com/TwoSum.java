package array.com;

public class TwoSum {

	public static void main(String[] args) {
		int[] arr= {3,4,5,6,7,10,12,15};
		int target=15;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==target) {
					System.out.println(i+ " "+j);
				}
			}
			
		}
	}

}
