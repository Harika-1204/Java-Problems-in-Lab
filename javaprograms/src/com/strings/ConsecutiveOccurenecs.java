package com.strings;
import java.util.Scanner;

public class ConsecutiveOccurenecs {

	public static void main(String[] args) {
		String str="programming";
		int[] arr=new int[127];
		for(int i=0;i<=str.length();i++) {
			char ch=str.charAt(i);
			arr[ch]++;
		}
	}
}