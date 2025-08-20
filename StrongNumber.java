package com.kalia.logical_Question;

public class StrongNumber {

	public static void main(String[] args) {
		int n=143;
		
		int temp=n;
		int r=0;
		int s=0;
		while(temp!=0) {
			r=temp%10;
			int f=1;
			for(int i=1;i<=r;i++) {
				f=f*i;
			}
			s=s+f;
			temp=temp/10;
		}
		if(s==n) {
			System.out.println("strong");
		}
		else {
			System.out.println("not strong ");
		}
		
	}

}
