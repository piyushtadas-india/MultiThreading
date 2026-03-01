package com.nit;

// thread is created by using " Thread " class
class MyThread1 extends Thread {
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("child thread : " + i);
		}
	}
}

public class ThreadClasssDemo4 {

	public static void main(String[] args) {
		MyThread1 t1 = new MyThread1();
		t1.start();

		for (int i = 1; i <= 100; i++) {
			System.out.println("main thread : " + i);
		}
	}
}
