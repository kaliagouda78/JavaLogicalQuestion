package com.kalia.logical_Question;

import java.util.Scanner;

public class Fectorial {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the your range :");
		int n=sc.nextInt();
		int f=1;
		for(int i=1;i<=n;i++) {
			f=f*i;
		}
       System.out.println(f);
       sc.close();
	}

}
