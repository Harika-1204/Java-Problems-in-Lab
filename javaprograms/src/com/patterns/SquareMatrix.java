package com.patterns;

public class SquareMatrix {
	

	public static void main(String[] args) {
		char[] ch= {'D','H','O','N','I'};
		char c1='A';
		
		for(int i=0;i<ch.length;i++) {
			for(int j=0;j<ch.length;j++) {
				if(i==j||(i+j==ch.length-1)) {
					System.out.print(ch[i]+" ");
					
				}else {
					System.out.print(c1 + " ");
					c1++;
					
					
				}
			}System.out.println();
			
		}
	}
	}