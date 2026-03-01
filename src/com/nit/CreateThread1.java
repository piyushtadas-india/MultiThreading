package com.nit;


class MyThread extends Thread {
	public void run() {
		// thread task
		System.out.println("hello");
	}
}

public class CreateThread1 {

	public static void main(String[] args) {
		MyThread t1 = new MyThread();
		t1.start();
	}
}

/*
 * How to Create Thread by using " Thread class " ? 
  * ---> 1] inherite the "Thread class " 
 * 2] Override the "run() 
 * " 3] create an instance of class. 
 * 4] start the thread.
 */
