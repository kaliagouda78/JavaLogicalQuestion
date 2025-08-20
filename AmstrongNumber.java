package com.kalia.logical_Question;

import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the your range :");
		int n=sc.nextInt();
		int c=0;
		for(int temp=n;temp!=0;temp=temp/10)c++;
		int temp=n;
		int s=0;
	
		while(temp!=0) {
			int r=0;
		 r=temp%10;
		 s+=pow(c,r);
		 temp=temp/10;
		}
		if(n==s) {
			System.out.println("ams");
		}
		else {
			System.out.println("not ams");
		}
		
	}

	private static int pow(int c, int r) {
		int result=1;
		while(c!=0) {
		result=result*r;
		c--;
		}
		return result;
		sc.close();
	}

}
