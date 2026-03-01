package com.nit;

class MThread6 extends Thread {
	public void run() {
		System.out.println("Is thread interrupted (1) : " + Thread.currentThread().isInterrupted());
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("hi : " + i);
				Thread.sleep(1000);

			}
		} catch (Exception e) {
			System.out.println(e);
		}

		System.out.println("Is thread interrupted (2): " + Thread.currentThread().isInterrupted());

	}
}

public class IsInterruptedDemo22 {
	public static void main(String[] args) throws InterruptedException {
		MThread6 m = new MThread6();
		m.start();

		m.interrupt();
	}
}