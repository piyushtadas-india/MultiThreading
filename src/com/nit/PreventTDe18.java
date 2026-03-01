package com.nit;

import java.util.Iterator;
// 
// prevent thread execution method

// join()  :-  program

class Mysix extends Thread {
	public void run() {
		// child thread ( thread-0)
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("child thread hi  : " + i);

			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}

class PreventTDe18 {
	public static void main(String[] args) {
		// main thread
		Mysix m4 = new Mysix();
		
		m4.start();

		try {
			m4.join(); // this line will be executed by main thread,
			 // thus main thread will wait for another thread (thread-0 - m4 )
			
			for (int i = 0; i <= 5; i++) {
				System.out.println("main thread hello  : " + i);
				Thread.sleep(1000);
			}
		} catch (Exception e) {
			System.out.println(e);
		}

	}
}