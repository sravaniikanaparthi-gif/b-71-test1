package com.javaintro;

public class Methods {
	static {
		Methods m=new Methods();
		m.method2();
	}
	static void method1() {
		method3();
		System.out.println("method 1 called");
	
	}
   void method2() {
	   method4();
	   
System.out.println("method 2 called");
	   
   }
   static void method3() {
	   System.out.println("method 3 called");
   }
   void method4() {
	   method1();
	   System.out.println("method 4 called");
   }

	public static void main(String[] args) {
		System.out.println("main method started...!");
	
		System.out.println("main method ended...!");
		// TODO Auto-generated method stub

	}

}
