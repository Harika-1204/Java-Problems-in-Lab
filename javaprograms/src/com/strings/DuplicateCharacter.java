package com.strings;

public class DuplicateCharacter {

	public static void main(String[] args) {
		String str="programming";
		
		int j;
		
		for( int i=0;i<str.length();i++) {
			for(j=0;j<i;j++) {
				if(str.charAt(i)==str.charAt(j)) {
					break;
					
				}
			}
				if(i==j) {
					System.out.println(str.charAt(i));
				}
				
				
			}
		}
	}


