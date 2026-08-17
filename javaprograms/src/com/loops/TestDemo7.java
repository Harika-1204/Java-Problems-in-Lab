package com.loops;

public class TestDemo7 {

	public static void main(String[] args) {
		int num=3550;
		int count=0;
		while(num>0) {
			num=num/10;
			count++;
		}
		System.out.println("count digits is"+count);
	}
	

}
