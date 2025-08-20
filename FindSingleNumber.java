package com.kalia.logical_Question;

public class FindSingleNumber {

	public static void main(String[] args) {
		int n=56;
		while(true) {
			int s=0;
			if(n >10) {
				while(n!=0) {
					s+=n%10;
					n=n/10;
				}
				n=s;
			}
			else {
			System.out.println(n);
			System.exit(0);
			}
		}
	}

}
 
