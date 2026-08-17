package array.com;

public class TestDemo1 {

	public static void main(String[] args) {
		int[] arr= {1,13,2,7,17,-22,1};
		int max=0;
		for(int i=0;i<=arr.length;i++) {
			for(int j=0;j<i;j++) {
				int profit=arr[i]-arr[j];
				if(profit>max) {
					max=profit;
				}
				
			}
			
		}
		
		System.out.println("maximum profit" +max);
	}

}
