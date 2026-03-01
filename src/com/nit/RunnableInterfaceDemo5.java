package com.nit;

//thread created by using " Runnable " interface 

class Mithread implements Runnable {

	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("child thread " + i);
		}
	}
}

	public class RunnableInterfaceDemo5 {
		public static void main(String[] args) {
			Mithread mt1 = new Mithread();
			Thread t = new Thread(mt1);
			t.start();

			for (int i = 1; i <= 10; i++) {
				System.out.println("main thread : " + i);
			}
			
			
		}
	} 

