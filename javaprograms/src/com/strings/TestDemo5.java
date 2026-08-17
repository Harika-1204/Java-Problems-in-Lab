package com.strings;

public class TestDemo5 {

	public static void main(String[] args) {
		String str="Madam";
		String str1="";
		for(int i=str.length()-1;i>=0;i--) {
			str1=str1+str.charAt(i);
			
		}
		if(str.equalsIgnoreCase(str1)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not a palindrome");
		}

	}

}
