package com.arrays;

public class EvenOdd {

	public static void main(String[] args) {
		int [] arr= {2,4,5,6,7,8};
		int evencount=0;
		int oddcount=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==0) {
				evencount=evencount+1;
				
			}
				else {
					oddcount=oddcount+1;
			
					
				}
			}System.out.println("even number" +evencount);
			System.out.println("odd number" +oddcount);
		}
			}


