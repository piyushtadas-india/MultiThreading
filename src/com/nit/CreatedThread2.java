package com.nit;

// Q 2] How to Create Thread by using " Runnable interface" ? 

class MyRun implements Runnable {

	public void run() {
		System.out.println("Thread is Running.....");

	}
}

	public class CreatedThread2 {
		public static void main(String[] args) {
        MyRun tr = new MyRun();
        Thread t = new Thread(tr);
        t.start();
		}
	}

/*
 * Q 2] How to Create Thread by using " Runnable interface" ? 
  * ---> 1] implements "Runnable interface " 
 *       2] Override the "run() 
 * "     3] create obj of class.
 *       4] create obj of thread class and pass the previous class obj in thread class constructor
 *         		MyRun tr = new MyRun();
           		Thread t = new Thread(tr);
 *       5] start() the thread.
 */
