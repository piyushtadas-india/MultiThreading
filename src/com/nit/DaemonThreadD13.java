package com.nit;

// Daemon thread cases

 class DaemonThreadD13 extends Thread
 {
	public void run()	
	{
		System.out.println("hi");
		System.out.println("child thread " + Thread.currentThread().isDaemon());
	}
	
	public static void main(String[] args) {
		DaemonThreadD13 mtd = new DaemonThreadD13();
		mtd.setDaemon(true);
		mtd.start();
		
		System.out.println("Main thread " + Thread.currentThread().isDaemon());
	} 
 }
 
  