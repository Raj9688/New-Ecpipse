package com.Finaalixe;

public class F1 {
	
	String s; 
	
	public F1(String s) {
		
		this.s=s;
	}
	
	void m1() {
		System.out.println("111111");
	}
	
	@Override
	protected void finalize(  ) throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("Finalize   "+this.s );
		super.finalize();
	}
	
	public static void main(String[] args) throws Throwable {
		

		F1 f=new F1("FIRST");

		F1 f1 =new F1("SECOND");
		f1=f;
		f.m1();
		System.gc();

		f1.m1();
		//f.finalize();
		System.out.println("2222");
		f1.m1();
		f.m1();

		
	}
	

}
