package com.javaintro;

public class HelloWorld {
      static void method1() {
    	  System.out.println("method1 called");
    	  HelloWorld m2=new HelloWorld();
    	  m2.method2();
      }
      void method2() {
    	  System.out.println("method2 called");
      }
      static void method3() {
    	  System.out.println("method3 called");
      }
	public static void main(String[] args) {
      System.out.println("main method started");
        method1();
        method3();
        System.out.println("main method ended");
      
   
      
	}

}
