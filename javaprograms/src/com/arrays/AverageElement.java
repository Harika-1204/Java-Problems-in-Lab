package com.arrays;

public class AverageElement {

	public static void main(String[] args) {
		int [] arr= {4,7,8,9,3,4,2};
		int sum=0;
	
	
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			
			
			
		}double avg=(double)sum/arr.length;
		System.out.println(avg);
		
	}

}
