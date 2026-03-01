package com.nit;

// performing multiple task from multiple thread 

class MultiThread1 extends Thread {
	public void run() {
		System.out.println("hi :- 1");
	}
}

class MultiThread11 extends Thread {
	public void run() {
		System.out.println("hello :- 2");
	}
}

class MultiThread111 extends Thread {
	public void run() {
		System.out.println("bye  :- 3");
	}
}

public class MTaskMthread9 {
	public static void main(String[] args) {

		MultiThread1 mys1 = new MultiThread1(); // thread
		mys1.start();

		MultiThread11 mys11 = new MultiThread11(); // thread
		mys11.start();

		MultiThread111 mys111 = new MultiThread111(); // thread
		mys111.start();

	}
}
