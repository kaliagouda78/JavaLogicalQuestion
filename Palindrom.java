package com.kalia.logical_Question;

import java.util.Scanner;

public class Palindrom {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter a number  :");
		int n=sc.nextInt();
		int temp=n;
		int s=0;
		while(temp!=0) {
		s=s*10+temp%10;
		temp=temp/10;
		}
		if(n==s) {
			System.out.println("pallindrom number");
		}
		else {
			System.out.println("not pallindrom number");
		}
sc.close();
	}

}
