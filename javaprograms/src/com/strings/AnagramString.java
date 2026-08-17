package com.strings;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		String str="madu";
		String str1="suma";
		if(str.length()!=str1.length()) {
			System.out.println("string length is not anagram");
		}
		else {
			char[] ch=str.toCharArray();
			char[] ch1=str1.toCharArray();			
		Arrays.sort(ch);
		Arrays.sort(ch1);
		if(Arrays.equals(ch, ch1)) {
			System.out.println("string is anagram");
		}
		else {
				System.out.println("string is not anagaram");
			}
		}
		
	}

}
