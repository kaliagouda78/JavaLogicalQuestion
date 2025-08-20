package com.kalia.logical_Question;

import java.util.Scanner;

public class CountNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the number :");
		int n=sc.nextInt();
		int c=0;
for(;n!=0;n=n/10)c++;
System.out.println(c);
sc.close();
	}
	

}
