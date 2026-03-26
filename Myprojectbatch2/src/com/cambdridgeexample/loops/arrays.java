package com.cambdridgeexample.loops;

import java.util.Arrays;

public class arrays {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int [] number=new int[10];
		
		for(int i=0;i<number.length;i++) {
			number[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(number));
	}

}
