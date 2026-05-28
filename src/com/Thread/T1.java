package com.Thread;

import java.security.DomainCombiner;

public class T1 extends Thread {
	
      @Override
    public void run() {    
    	  
    	  for(int i=0;i<10;i++) {
    		  System.out.println(i+"  "+currentThread().getName());
    		  if(i==5&&currentThread().getName()=="Thread--1") {
    			  try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
    	}
    		  
    		  System.out.println(i);
			  if (i==9) {
				  notifyAll();
			  }

    	  }
      }
      
      
      public static void main(String[] args) {
		
      for(char c='A';c<='Z';c++) {
    	  System.out.println(c);
      }
      T1 tt1=new T1();
      T1 tt2=new T1();
      tt1.setName("Thread--1");
      tt2.setName("Thread--2");
      tt1.start();
       
      tt2.start();
      
     
        
        
    	  
    	  
	}

}
