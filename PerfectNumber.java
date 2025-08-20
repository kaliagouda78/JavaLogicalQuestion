package com.kalia.logical_Question;

public class PerfectNumber {

	public static void main(String[] args) {
		int n=6;
		int temp=n;
		int s=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				s=s+i;
			}
		}
    if(temp==s) {
    	System.out.println("Perfect number");
    }
    else {
    	System.out.println("not Perfect number");
    }
	}

}
