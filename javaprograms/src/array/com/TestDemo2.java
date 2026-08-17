package array.com;

import java.util.Arrays;

public class TestDemo2 {

	public static void main(String[] args) {
	int[] arr1= {1,3,5,7};
	int[] arr2= {2,4,6,8};
	int[] k=new int[arr1.length+arr2.length];
	
	for(int i=0;i<arr1.length;i++) {
		k[i]=arr1[i];
	}
		for(int j=0;j<arr2.length;j++) {
			k[arr1.length+j]=arr2[j];
			
			
		}
		
		for(int i=0;i<k.length;i++) {
			for(int j=i+1;j<k.length;j++) {
				if(k[i]>k[j]) {
					int temp=k[i];
					k[i]=k[j];
					k[j]=temp;
				}	
			}System.out.println(Arrays.toString(k));
				
		}
		
		
	}

}

