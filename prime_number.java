package com.kalia.logical_Question;

import java.util.Scanner;

public class prime_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the your range :");
		int n=sc.nextInt();
		for(int j=1;j<=n;j++) {
			int c=0;
		for(int i=1;i<=j;i++) {
			if(j%i==0)c++;
		}
		 if(c==2) {
	    	   System.out.print(" "+j);
	       }
	       
		}
		sc.close();
      
	}

}
