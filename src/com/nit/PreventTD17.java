package com.nit;

import java.util.Iterator;

// prevent thread execution method

// yield() :-
// join()  :- 

class Myfive extends Thread {
	public void run() {
         // child thread  ( thread-0)
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " : " + Thread.currentThread().getName());
		}
	}
}

class PreventTD17 {
	public static void main(String[] args) {
		// main thread
		Myfive m4 = new Myfive();
		m4.start();
		
		Thread.yield();
		

		for (int i = 0; i <= 10; i++) {
			System.out.println(i + ": " + Thread.currentThread().getName());
		}

	}
}