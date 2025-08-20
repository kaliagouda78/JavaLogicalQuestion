package com.kalia.logical_Question;

public class SumOfDevisor {

	public static void main(String[] args) {
		int n=6;
		int s=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
			s=s+i;	
			}
		}
		System.out.println(s);

	}

}
