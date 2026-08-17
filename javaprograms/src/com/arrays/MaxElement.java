package com.arrays;

import java.util.Arrays;

public class MaxElement {

public static void main(String[] args) {
//		int [] arr= {0,1,2,3,4};
//		int max=arr[0];
//		for(int i=1;i<arr.length;i++) {
//			if(arr[i]>max) {
//				max=arr[i];
//			}
//		}System.out.println(max);
//	}
	int [] arr= {5,4,3,7,8,1};
	Arrays.sort(arr);

	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
	
	System.out.println("Maximun element:"+arr[arr.length-1]);
	
	
}
}
