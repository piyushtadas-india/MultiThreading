package com.nit;

// 7. Can we start a thread twice in Java? Why or why not?
// --->No, we cannot start a thread twice.
// --->If we try to call start() again on the same thread, 
//        IllegalThreadStateException is thrown.



class HeThread extends Thread {
	public void run() {
		System.out.println("Thread Running ....");
	}
}

public class StartTwiceThread3 {
	public static void main(String[] args) {
       
		HeThread ht = new HeThread();
		ht.start();  // works file
		ht.start(); //  ERROR! IllegalThreadStateException
	}

}

//  Reason: Once a thread moves to the "Terminated" state, it cannot restart.

