package com.kalia.logical_Question;

public class Fibonacci_series {

	public static void main(String[] args) {
		int num=10;
		int n1=0;
		System.out.print(n1);
		int n2=1;
		int sum=0;
		for(int i=1;i<=num;i++) {
			sum=n1+n2;
			n1=n2;
			n2=sum;
		    System.out.print(" "+n1);
		    }
}
}
