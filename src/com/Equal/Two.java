package com.Equal;

public class Two {

	
	void m1() {
		System.out.println("AAAAA");
	}
	
	public static void main(String[] args) {
		
		One a=new One(1,2);
		Two b=new Two();
		One a1=new One(1,2);
		boolean c=a.equals(a1);
		System.out.println(c);
		
		System.out.println(a.hashCode());
		System.out.println(a1.hashCode());
		
	}
	
	
}
